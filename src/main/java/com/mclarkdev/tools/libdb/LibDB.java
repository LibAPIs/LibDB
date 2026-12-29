package com.mclarkdev.tools.libdb;

import java.util.HashMap;
import java.util.Map;

/**
 * LibDB // LibDB
 * 
 * A simple helper library for managing connections and interactions with
 * different database layers.
 * 
 * @author Matthew R. Clark (MClarkDev.com, 2021-2026)
 */
public class LibDB {

	private static final HashMap<LibDBType, Class<? extends LibDBAdapter>> adapters = new HashMap<>();

	/**
	 * Disallow instantiation.
	 */
	private LibDB() {
	}

	/**
	 * Registers an adapter, replacing any previous mapping for the same type.
	 *
	 * @param type database type used to match JDBC connection strings
	 * @param adapter implementation with a public constructor taking the JDBC string
	 */
	public static void loadAdapter(LibDBType type, Class<? extends LibDBAdapter> adapter) {

		adapters.put(type, adapter);
	}

	/**
	 * Create a new database connection adapter with the given JDBC string.
	 * 
	 * @param jdbcString database connection string
	 * @return a new matching adapter, or {@code null} if none matches or construction fails
	 */
	public static LibDBAdapter newInstance(String jdbcString) {

		try {

			// Loop each of the configured adapters
			for (Map.Entry<LibDBType, Class<? extends LibDBAdapter>> entry : adapters.entrySet()) {

				// Skip if not matching adapter string
				if (!entry.getKey().matches(jdbcString)) {
					continue;
				}

				// Create and return new instance of the adapter object
				return entry.getValue().getConstructor(String.class).newInstance(jdbcString);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
