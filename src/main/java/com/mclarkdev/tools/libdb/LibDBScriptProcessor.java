package com.mclarkdev.tools.libdb;

import java.util.ArrayList;

/**
 * LibDB // LibDBScriptProcessor
 * 
 * @author Matthew R. Clark (MClarkDev.com, 2021-2026)
 */
public class LibDBScriptProcessor {

	/**
	 * Splits a script into commands. Each nonempty line is cut at the first
	 * {@code #}, even inside quoted text. Only the first {@code ;;} on each
	 * line ends a command. One semicolon is retained and any remaining text
	 * starts the next command. An unterminated final command is discarded.
	 *
	 * @param blob script contents with newline-separated lines
	 * @return terminated commands in input order
	 */
	public static String[] parseFile(String blob) {

		ArrayList<String> queries = new ArrayList<>();

		// loop each line
		String query = "";
		String blobLines[] = blob.split("\n");
		for (String queryLine : blobLines) {

			// ignore empty lines
			if (queryLine.length() == 0) {
				continue;
			}

			// ignore anything after a comment mark
			if (queryLine.contains("#")) {

				queryLine = queryLine.substring(0, queryLine.indexOf("#"));
			}

			// break at the end of a command
			if (queryLine.contains(";;")) {

				// add everything before the terminator
				query += queryLine.substring(0, queryLine.indexOf(";;") + 1);

				// add to the list
				queries.add(query);

				// begin parsing next query
				query = queryLine.substring(queryLine.indexOf(";;") + 2, queryLine.length());
			} else {

				// or add to the command string
				query += queryLine + "\n";
			}
		}

		// return an array of queries
		return queries.toArray(new String[queries.size()]);
	}
}
