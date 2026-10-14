package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedNexusProfileViews {
    private BatchedNexusProfileViews() {}

    public static BatchedNexusProfileView toBatchedNexusProfileView(BatchedNexusProfile item) {
        return new BatchedNexusProfileView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getVersion()),
                item.getOwnerId(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedNexusProfileView> toBatchedNexusProfileViews(List<BatchedNexusProfile> items) {
        List<BatchedNexusProfileView> views = new ArrayList<>();
        for (BatchedNexusProfile item : items) {
            views.add(toBatchedNexusProfileView(item));
        }
        return views;
    }

    public static double sumBatchedNexusProfileView(BatchedNexusProfileView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedMinimum + (double) parsedWindowDays + parsedInterestRate;
    }
}
