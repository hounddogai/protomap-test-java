package com.acme.finance.kit.table;

import java.util.ArrayList;
import java.util.List;

public record Table(String title, List<String> headers, List<List<String>> rows) {
    public void addRow(List<String> cells) {
        if (cells.size() != headers.size()) {
            throw new IllegalStateException(String.format("row has %s cells, table %s has %s columns", cells.size(), title, headers.size()));
        }
        rows.add(cells);
    }

    public List<Integer> widths() {
        List<Integer> widths = new ArrayList<>();
        for (String header : headers) {
            widths.add(header.length());
        }
        for (List<String> row : rows) {
            for (int i = 0; i < row.size(); i++) {
                if (row.get(i).length() > widths.get(i)) {
                    widths.set(i, row.get(i).length());
                }
            }
        }
        return widths;
    }

    public String render() {
        List<Integer> widths = widths();
        List<String> lines = new ArrayList<>(List.of(title));
        List<String> head = new ArrayList<>();
        for (int i = 0; i < headers.size(); i++) {
            head.add(headers.get(i) + " ".repeat(Math.max(0, widths.get(i) - headers.get(i).length())));
        }
        lines.add(String.join(" | ", head));
        for (List<String> row : rows) {
            List<String> padded = new ArrayList<>();
            for (int i = 0; i < row.size(); i++) {
                padded.add(row.get(i) + " ".repeat(Math.max(0, widths.get(i) - row.get(i).length())));
            }
            lines.add(String.join(" | ", padded));
        }
        return String.join("\n", lines);
    }

    public String csv() {
        List<String> lines = new ArrayList<>(List.of(String.join(",", headers)));
        for (List<String> row : rows) {
            lines.add(String.join(",", row));
        }
        return String.join("\n", lines);
    }
}
