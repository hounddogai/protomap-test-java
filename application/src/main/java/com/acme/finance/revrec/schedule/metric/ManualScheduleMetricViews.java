package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualScheduleMetricViews {
    private ManualScheduleMetricViews() {}

    public static ManualScheduleMetricView toManualScheduleMetricView(ManualScheduleMetric item) {
        return new ManualScheduleMetricView(
                item.getCode(),
                item.getLabel(),
                item.getPhone(),
                item.getName(),
                item.getCostCenter(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualScheduleMetricView> toManualScheduleMetricViews(List<ManualScheduleMetric> items) {
        List<ManualScheduleMetricView> views = new ArrayList<>();
        for (ManualScheduleMetric item : items) {
            views.add(toManualScheduleMetricView(item));
        }
        return views;
    }

    public static double sumManualScheduleMetricView(ManualScheduleMetricView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedInterestRate;
    }
}
