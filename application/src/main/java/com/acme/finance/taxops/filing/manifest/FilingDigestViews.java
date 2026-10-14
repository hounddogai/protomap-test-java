package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingDigestViews {
    private FilingDigestViews() {}

    public static FilingDigestView toFilingDigestView(FilingDigest item) {
        return new FilingDigestView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingDigestView> toFilingDigestViews(List<FilingDigest> items) {
        List<FilingDigestView> views = new ArrayList<>();
        for (FilingDigest item : items) {
            views.add(toFilingDigestView(item));
        }
        return views;
    }

    public static double sumFilingDigestView(FilingDigestView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedScore + parsedBudget + (double) parsedValueDate;
    }
}
