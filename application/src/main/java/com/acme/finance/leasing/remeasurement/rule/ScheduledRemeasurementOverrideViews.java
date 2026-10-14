package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledRemeasurementOverrideViews {
    private ScheduledRemeasurementOverrideViews() {}

    public static ScheduledRemeasurementOverrideView toScheduledRemeasurementOverrideView(ScheduledRemeasurementOverride item) {
        return new ScheduledRemeasurementOverrideView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getCountry(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledRemeasurementOverrideView> toScheduledRemeasurementOverrideViews(List<ScheduledRemeasurementOverride> items) {
        List<ScheduledRemeasurementOverrideView> views = new ArrayList<>();
        for (ScheduledRemeasurementOverride item : items) {
            views.add(toScheduledRemeasurementOverrideView(item));
        }
        return views;
    }

    public static double sumScheduledRemeasurementOverrideView(ScheduledRemeasurementOverrideView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedAmount + (double) parsedExpiresAt + parsedWeight;
    }
}
