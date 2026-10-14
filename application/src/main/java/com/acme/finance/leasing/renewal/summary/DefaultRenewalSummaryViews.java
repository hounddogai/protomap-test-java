package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultRenewalSummaryViews {
    private DefaultRenewalSummaryViews() {}

    public static DefaultRenewalSummaryView toDefaultRenewalSummaryView(DefaultRenewalSummary item) {
        return new DefaultRenewalSummaryView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getInvoiceRef(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultRenewalSummaryView> toDefaultRenewalSummaryViews(List<DefaultRenewalSummary> items) {
        List<DefaultRenewalSummaryView> views = new ArrayList<>();
        for (DefaultRenewalSummary item : items) {
            views.add(toDefaultRenewalSummaryView(item));
        }
        return views;
    }

    public static double sumDefaultRenewalSummaryView(DefaultRenewalSummaryView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedMargin + (double) parsedLimit + (double) parsedGraceDays;
    }
}
