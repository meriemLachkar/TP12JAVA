package com.example.tp;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvParser {
	public static List<Record> readCsv(String path) throws IOException {
		List<Record> records = new ArrayList<>();

		FileReader fReader = new FileReader(path);
		BufferedReader bReader = new BufferedReader(fReader);
		String line;
		bReader.readLine();
		while ((line = bReader.readLine()) != null) {
			String[] s = line.split(";");

			int id = Integer.parseInt(s[0].trim());
			String Name = s[1].trim();
			double score = Double.parseDouble(s[2].trim());

			Record r = new Record(id, Name, score);
			records.add(r);
		}
		bReader.close();
		return records;
	}

	public static void writeCsv(List<Record> records, String path) throws IOException {
		FileWriter fWriter = new FileWriter(path);
		BufferedWriter bWriter = new BufferedWriter(fWriter);

		for (Record record : records) {
			bWriter.write(record.getId() + "," + record.getName() + "," + record.getScore());
			bWriter.newLine();
		}
		bWriter.close();
	}
}
