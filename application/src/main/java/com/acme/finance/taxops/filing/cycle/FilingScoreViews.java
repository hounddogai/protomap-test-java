package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingScoreViews {
    private FilingScoreViews() {}

    public static FilingScoreView toFilingScoreView(FilingScore item) {
        return new FilingScoreView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getEntityCode(),
                Text.truncate(item.getNotes(), 64),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getReviewer(), 120),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getQuantity()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingScoreView> toFilingScoreViews(List<FilingScore> items) {
        List<FilingScoreView> views = new ArrayList<>();
        for (FilingScore item : items) {
            views.add(toFilingScoreView(item));
        }
        return views;
    }

    public static double sumFilingScoreView(FilingScoreView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedAttempts + parsedExposure + (double) parsedQuantity;
    }
}
