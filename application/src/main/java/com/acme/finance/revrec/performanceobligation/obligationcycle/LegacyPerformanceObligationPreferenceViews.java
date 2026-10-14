package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPerformanceObligationPreferenceViews {
    private LegacyPerformanceObligationPreferenceViews() {}

    public static LegacyPerformanceObligationPreferenceView toLegacyPerformanceObligationPreferenceView(LegacyPerformanceObligationPreference item) {
        return new LegacyPerformanceObligationPreferenceView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getSource(), 120),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyPerformanceObligationPreferenceView> toLegacyPerformanceObligationPreferenceViews(List<LegacyPerformanceObligationPreference> items) {
        List<LegacyPerformanceObligationPreferenceView> views = new ArrayList<>();
        for (LegacyPerformanceObligationPreference item : items) {
            views.add(toLegacyPerformanceObligationPreferenceView(item));
        }
        return views;
    }

    public static double sumLegacyPerformanceObligationPreferenceView(LegacyPerformanceObligationPreferenceView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedCeiling + parsedDiscount + (double) parsedCapacity;
    }
}
