package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionSummaryViews {
    private DistributionSummaryViews() {}

    public static DistributionSummaryView toDistributionSummaryView(DistributionSummary item) {
        return new DistributionSummaryView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 40),
                item.getSegment(),
                Integer.toString(item.getDurationMinutes()),
                item.getTimezone(),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionSummaryView> toDistributionSummaryViews(List<DistributionSummary> items) {
        List<DistributionSummaryView> views = new ArrayList<>();
        for (DistributionSummary item : items) {
            views.add(toDistributionSummaryView(item));
        }
        return views;
    }

    public static double sumDistributionSummaryView(DistributionSummaryView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
