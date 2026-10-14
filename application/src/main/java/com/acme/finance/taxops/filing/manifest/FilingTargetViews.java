package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingTargetViews {
    private FilingTargetViews() {}

    public static FilingTargetView toFilingTargetView(FilingTarget item) {
        return new FilingTargetView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getDurationMinutes()),
                item.getInvoiceRef(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingTargetView> toFilingTargetViews(List<FilingTarget> items) {
        List<FilingTargetView> views = new ArrayList<>();
        for (FilingTarget item : items) {
            views.add(toFilingTargetView(item));
        }
        return views;
    }

    public static double sumFilingTargetView(FilingTargetView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return parsedBudget + (double) parsedExpiresAt + (double) parsedCapacity;
    }
}
