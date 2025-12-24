package com.example.tp;

import java.io.Serializable;

public class Record implements Serializable {
	int id;
	String name;
	double score;

	public Record(int id, String name, double score) {
		super();
		this.id = id;
		this.name = name;
		this.score = score;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getScore() {
		return score;
	}

	public void setScore(double score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return "Record [id=" + id + ", name=" + name + ", score=" + score + "]";
	}

}
