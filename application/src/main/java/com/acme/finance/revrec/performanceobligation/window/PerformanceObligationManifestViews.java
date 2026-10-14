package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationManifestViews {
    private PerformanceObligationManifestViews() {}

    public static PerformanceObligationManifestView toPerformanceObligationManifestView(PerformanceObligationManifest item) {
        return new PerformanceObligationManifestView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isActive()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getSource(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationManifestView> toPerformanceObligationManifestViews(List<PerformanceObligationManifest> items) {
        List<PerformanceObligationManifestView> views = new ArrayList<>();
        for (PerformanceObligationManifest item : items) {
            views.add(toPerformanceObligationManifestView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationManifestView(PerformanceObligationManifestView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedCost + (double) parsedEndsAt + parsedFloorValue;
    }
}
