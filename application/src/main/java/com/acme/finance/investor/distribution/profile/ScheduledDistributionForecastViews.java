package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledDistributionForecastViews {
    private ScheduledDistributionForecastViews() {}

    public static ScheduledDistributionForecastView toScheduledDistributionForecastView(ScheduledDistributionForecast item) {
        return new ScheduledDistributionForecastView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getNotes(), 80),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isPinned()),
                item.getName(),
                Text.truncate(item.getSummary(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledDistributionForecastView> toScheduledDistributionForecastViews(List<ScheduledDistributionForecast> items) {
        List<ScheduledDistributionForecastView> views = new ArrayList<>();
        for (ScheduledDistributionForecast item : items) {
            views.add(toScheduledDistributionForecastView(item));
        }
        return views;
    }

    public static double sumScheduledDistributionForecastView(ScheduledDistributionForecastView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedAmount + (double) parsedQuantity;
    }
}
