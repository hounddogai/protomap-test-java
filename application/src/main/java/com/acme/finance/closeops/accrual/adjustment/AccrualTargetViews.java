package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualTargetViews {
    private AccrualTargetViews() {}

    public static AccrualTargetView toAccrualTargetView(AccrualTarget item) {
        return new AccrualTargetView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 80),
                String.valueOf(item.isPinned()),
                item.getDescription(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getChannel(), 64),
                Text.truncate(item.getEntityCode(), 120),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualTargetView> toAccrualTargetViews(List<AccrualTarget> items) {
        List<AccrualTargetView> views = new ArrayList<>();
        for (AccrualTarget item : items) {
            views.add(toAccrualTargetView(item));
        }
        return views;
    }

    public static double sumAccrualTargetView(AccrualTargetView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return (double) parsedRetries + parsedThreshold + (double) parsedCapacity;
    }
}
