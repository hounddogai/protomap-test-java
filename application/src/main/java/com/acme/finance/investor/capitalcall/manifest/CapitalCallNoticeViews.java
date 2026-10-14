package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallNoticeViews {
    private CapitalCallNoticeViews() {}

    public static CapitalCallNoticeView toCapitalCallNoticeView(CapitalCallNotice item) {
        return new CapitalCallNoticeView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getTimezone(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getBookingDate()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallNoticeView> toCapitalCallNoticeViews(List<CapitalCallNotice> items) {
        List<CapitalCallNoticeView> views = new ArrayList<>();
        for (CapitalCallNotice item : items) {
            views.add(toCapitalCallNoticeView(item));
        }
        return views;
    }

    public static double sumCapitalCallNoticeView(CapitalCallNoticeView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedThreshold + (double) parsedBatchSize + parsedCost;
    }
}
