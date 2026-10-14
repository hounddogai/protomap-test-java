package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingThresholdViews {
    private FilingThresholdViews() {}

    public static FilingThresholdView toFilingThresholdView(FilingThreshold item) {
        return new FilingThresholdView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getRegion(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getCurrency(), 64),
                item.getTitle(),
                Text.truncate(item.getEntityCode(), 40),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingThresholdView> toFilingThresholdViews(List<FilingThreshold> items) {
        List<FilingThresholdView> views = new ArrayList<>();
        for (FilingThreshold item : items) {
            views.add(toFilingThresholdView(item));
        }
        return views;
    }

    public static double sumFilingThresholdView(FilingThresholdView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedCost + (double) parsedDurationMinutes + parsedWeight;
    }
}
