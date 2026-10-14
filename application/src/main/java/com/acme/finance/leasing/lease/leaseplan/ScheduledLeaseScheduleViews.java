package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledLeaseScheduleViews {
    private ScheduledLeaseScheduleViews() {}

    public static ScheduledLeaseScheduleView toScheduledLeaseScheduleView(ScheduledLeaseSchedule item) {
        return new ScheduledLeaseScheduleView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getFiscalPeriod(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledLeaseScheduleView> toScheduledLeaseScheduleViews(List<ScheduledLeaseSchedule> items) {
        List<ScheduledLeaseScheduleView> views = new ArrayList<>();
        for (ScheduledLeaseSchedule item : items) {
            views.add(toScheduledLeaseScheduleView(item));
        }
        return views;
    }

    public static double sumScheduledLeaseScheduleView(ScheduledLeaseScheduleView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedExposure + parsedWeight;
    }
}
