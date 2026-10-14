package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingAllocationSummaryViews {
    private RollingAllocationSummaryViews() {}

    public static RollingAllocationSummaryView toRollingAllocationSummaryView(RollingAllocationSummary item) {
        return new RollingAllocationSummaryView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getWindowDays()),
                item.getReviewer(),
                Text.truncate(item.getCurrency(), 40),
                Text.truncate(item.getChecksum(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingAllocationSummaryView> toRollingAllocationSummaryViews(List<RollingAllocationSummary> items) {
        List<RollingAllocationSummaryView> views = new ArrayList<>();
        for (RollingAllocationSummary item : items) {
            views.add(toRollingAllocationSummaryView(item));
        }
        return views;
    }

    public static double sumRollingAllocationSummaryView(RollingAllocationSummaryView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedMinimum + (double) parsedTenorDays + (double) parsedWindowDays;
    }
}
