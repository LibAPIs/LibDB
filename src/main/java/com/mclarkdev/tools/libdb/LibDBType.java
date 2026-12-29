package com.mclarkdev.tools.libdb;

/**
 * LibDB // LibDBType
 * 
 * @author Matthew R. Clark (MClarkDev.com, 2021-2026)
 */
public enum LibDBType {

	/** Matches connection strings beginning with {@code jdbc:mysql://}. */
	MYSQL("jdbc:mysql://.*"),

	/** Matches connection strings beginning with {@code jdbc:sqlite:}. */
	SQLITE("jdbc:sqlite:.*");

	private final String format;

	LibDBType(String format) {
		this.format = format;
	}

	/**
	 * Returns the pattern used by {@link #matches(String)}.
	 *
	 * @return the JDBC regular expression
	 */
	public String getFormat() {
		return format;
	}

	/**
	 * Checks the entire connection string against this type's case-sensitive pattern.
	 * This does not attempt to open a connection.
	 *
	 * @param jdbcString JDBC connection string
	 * @return whether the pattern matches
	 */
	public boolean matches(String jdbcString) {
		return jdbcString.matches(format);
	}
}
