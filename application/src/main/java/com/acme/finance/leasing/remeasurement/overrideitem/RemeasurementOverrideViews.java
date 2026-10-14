package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementOverrideViews {
    private RemeasurementOverrideViews() {}

    public static RemeasurementOverrideView toRemeasurementOverrideView(RemeasurementOverride item) {
        return new RemeasurementOverrideView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementOverrideView> toRemeasurementOverrideViews(List<RemeasurementOverride> items) {
        List<RemeasurementOverrideView> views = new ArrayList<>();
        for (RemeasurementOverride item : items) {
            views.add(toRemeasurementOverrideView(item));
        }
        return views;
    }

    public static double sumRemeasurementOverrideView(RemeasurementOverrideView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedTenorDays + (double) parsedEndsAt + parsedInterestRate;
    }
}
