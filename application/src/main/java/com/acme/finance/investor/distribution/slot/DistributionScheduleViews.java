package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionScheduleViews {
    private DistributionScheduleViews() {}

    public static DistributionScheduleView toDistributionScheduleView(DistributionSchedule item) {
        return new DistributionScheduleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getCurrency(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionScheduleView> toDistributionScheduleViews(List<DistributionSchedule> items) {
        List<DistributionScheduleView> views = new ArrayList<>();
        for (DistributionSchedule item : items) {
            views.add(toDistributionScheduleView(item));
        }
        return views;
    }

    public static double sumDistributionScheduleView(DistributionScheduleView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedFloorValue + (double) parsedWindowDays;
    }
}
