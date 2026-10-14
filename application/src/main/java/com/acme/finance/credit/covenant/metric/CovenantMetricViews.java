package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantMetricViews {
    private CovenantMetricViews() {}

    public static CovenantMetricView toCovenantMetricView(CovenantMetric item) {
        return new CovenantMetricView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getEntityCode(), 120),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getChecksum(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantMetricView> toCovenantMetricViews(List<CovenantMetric> items) {
        List<CovenantMetricView> views = new ArrayList<>();
        for (CovenantMetric item : items) {
            views.add(toCovenantMetricView(item));
        }
        return views;
    }

    public static double sumCovenantMetricView(CovenantMetricView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedDurationMinutes + (double) parsedTenorDays + parsedThreshold;
    }
}
