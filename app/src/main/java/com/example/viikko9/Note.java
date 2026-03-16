package com.example.viikko9;

import java.util.Calendar;

public class Note {
	private static int counter = 0;
	public int Id;
	public String title;
	public String content;
	public String timeAndDate;

	public Note(String title, String content) {
		this.Id = ++counter;
		this.title = title;
		this.content = content;
		this.timeAndDate = getCurrentTimeAndDate();
	}

	private static String getCurrentTimeAndDate() {
		Calendar calendar = Calendar.getInstance();
		int hour = calendar.get(Calendar.HOUR_OF_DAY);
		int minute = calendar.get(Calendar.MINUTE);
		int day = calendar.get(Calendar.DAY_OF_MONTH);
		int month = calendar.get(Calendar.MONTH) + 1;
		int year = calendar.get(Calendar.YEAR);

		return String.format("%02d:%02d %02d.%02d.%04d", hour, minute, day, month, year);
	}
}
