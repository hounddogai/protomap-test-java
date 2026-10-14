package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledEliminationEstimateViews {
    private ScheduledEliminationEstimateViews() {}

    public static ScheduledEliminationEstimateView toScheduledEliminationEstimateView(ScheduledEliminationEstimate item) {
        return new ScheduledEliminationEstimateView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getChannel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getGlAccount(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledEliminationEstimateView> toScheduledEliminationEstimateViews(List<ScheduledEliminationEstimate> items) {
        List<ScheduledEliminationEstimateView> views = new ArrayList<>();
        for (ScheduledEliminationEstimate item : items) {
            views.add(toScheduledEliminationEstimateView(item));
        }
        return views;
    }

    public static double sumScheduledEliminationEstimateView(ScheduledEliminationEstimateView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedUpdatedAt + (double) parsedVersion + parsedMaximum;
    }
}
