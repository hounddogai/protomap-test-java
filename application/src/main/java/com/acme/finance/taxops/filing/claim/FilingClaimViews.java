package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingClaimViews {
    private FilingClaimViews() {}

    public static FilingClaimView toFilingClaimView(FilingClaim item) {
        return new FilingClaimView(
                item.getCode(),
                item.getTitle(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getExternalRef(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingClaimView> toFilingClaimViews(List<FilingClaim> items) {
        List<FilingClaimView> views = new ArrayList<>();
        for (FilingClaim item : items) {
            views.add(toFilingClaimView(item));
        }
        return views;
    }

    public static double sumFilingClaimView(FilingClaimView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedScore + (double) parsedWindowDays + parsedMargin;
    }
}
