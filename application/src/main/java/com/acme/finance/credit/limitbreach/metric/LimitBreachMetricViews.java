package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachMetricViews {
    private LimitBreachMetricViews() {}

    public static LimitBreachMetricView toLimitBreachMetricView(LimitBreachMetric item) {
        return new LimitBreachMetricView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getSource(), 40),
                Text.truncate(item.getTimezone(), 80),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachMetricView> toLimitBreachMetricViews(List<LimitBreachMetric> items) {
        List<LimitBreachMetricView> views = new ArrayList<>();
        for (LimitBreachMetric item : items) {
            views.add(toLimitBreachMetricView(item));
        }
        return views;
    }

    public static double sumLimitBreachMetricView(LimitBreachMetricView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedStartsAt + parsedScore;
    }
}
