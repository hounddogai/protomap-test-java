package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementScheduleViews {
    private RemeasurementScheduleViews() {}

    public static RemeasurementScheduleView toRemeasurementScheduleView(RemeasurementSchedule item) {
        return new RemeasurementScheduleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getReviewer(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getNotes(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementScheduleView> toRemeasurementScheduleViews(List<RemeasurementSchedule> items) {
        List<RemeasurementScheduleView> views = new ArrayList<>();
        for (RemeasurementSchedule item : items) {
            views.add(toRemeasurementScheduleView(item));
        }
        return views;
    }

    public static double sumRemeasurementScheduleView(RemeasurementScheduleView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedApprovalLimit;
    }
}
