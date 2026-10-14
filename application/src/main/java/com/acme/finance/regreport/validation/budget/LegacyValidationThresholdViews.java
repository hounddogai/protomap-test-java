package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyValidationThresholdViews {
    private LegacyValidationThresholdViews() {}

    public static LegacyValidationThresholdView toLegacyValidationThresholdView(LegacyValidationThreshold item) {
        return new LegacyValidationThresholdView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.valueOf(item.isPinned()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyValidationThresholdView> toLegacyValidationThresholdViews(List<LegacyValidationThreshold> items) {
        List<LegacyValidationThresholdView> views = new ArrayList<>();
        for (LegacyValidationThreshold item : items) {
            views.add(toLegacyValidationThresholdView(item));
        }
        return views;
    }

    public static double sumLegacyValidationThresholdView(LegacyValidationThresholdView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return parsedThreshold + parsedMinimum + (double) parsedCapacity;
    }
}
