package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepAllocationViews {
    private SweepAllocationViews() {}

    public static SweepAllocationView toSweepAllocationView(SweepAllocation item) {
        return new SweepAllocationView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getGraceDays()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepAllocationView> toSweepAllocationViews(List<SweepAllocation> items) {
        List<SweepAllocationView> views = new ArrayList<>();
        for (SweepAllocation item : items) {
            views.add(toSweepAllocationView(item));
        }
        return views;
    }

    public static double sumSweepAllocationView(SweepAllocationView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedGraceDays + parsedMinimum + parsedMaximum;
    }
}
