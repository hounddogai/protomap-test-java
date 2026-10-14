package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackWithholdingDigestViews {
    private FallbackWithholdingDigestViews() {}

    public static FallbackWithholdingDigestView toFallbackWithholdingDigestView(FallbackWithholdingDigest item) {
        return new FallbackWithholdingDigestView(
                item.getCode(),
                item.getName(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getRetries()),
                item.getSummary(),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackWithholdingDigestView> toFallbackWithholdingDigestViews(List<FallbackWithholdingDigest> items) {
        List<FallbackWithholdingDigestView> views = new ArrayList<>();
        for (FallbackWithholdingDigest item : items) {
            views.add(toFallbackWithholdingDigestView(item));
        }
        return views;
    }

    public static double sumFallbackWithholdingDigestView(FallbackWithholdingDigestView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedDiscount + (double) parsedRetries;
    }
}
