package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingRecordViews {
    private FilingRecordViews() {}

    public static FilingRecordView toFilingRecordView(FilingRecord item) {
        return new FilingRecordView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getReviewer(),
                item.getCostCenter(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingRecordView> toFilingRecordViews(List<FilingRecord> items) {
        List<FilingRecordView> views = new ArrayList<>();
        for (FilingRecord item : items) {
            views.add(toFilingRecordView(item));
        }
        return views;
    }

    public static double sumFilingRecordView(FilingRecordView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedRate + (double) parsedAttempts + parsedCost;
    }
}
