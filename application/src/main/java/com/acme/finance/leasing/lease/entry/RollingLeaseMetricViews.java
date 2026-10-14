package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingLeaseMetricViews {
    private RollingLeaseMetricViews() {}

    public static RollingLeaseMetricView toRollingLeaseMetricView(RollingLeaseMetric item) {
        return new RollingLeaseMetricView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getOwnerId(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingLeaseMetricView> toRollingLeaseMetricViews(List<RollingLeaseMetric> items) {
        List<RollingLeaseMetricView> views = new ArrayList<>();
        for (RollingLeaseMetric item : items) {
            views.add(toRollingLeaseMetricView(item));
        }
        return views;
    }

    public static double sumRollingLeaseMetricView(RollingLeaseMetricView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedMinimum + (double) parsedWindowDays + (double) parsedStartsAt;
    }
}
