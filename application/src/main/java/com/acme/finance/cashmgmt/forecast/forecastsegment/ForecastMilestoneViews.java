package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastMilestoneViews {
    private ForecastMilestoneViews() {}

    public static ForecastMilestoneView toForecastMilestoneView(ForecastMilestone item) {
        return new ForecastMilestoneView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getCostCenter(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getReviewer(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastMilestoneView> toForecastMilestoneViews(List<ForecastMilestone> items) {
        List<ForecastMilestoneView> views = new ArrayList<>();
        for (ForecastMilestone item : items) {
            views.add(toForecastMilestoneView(item));
        }
        return views;
    }

    public static double sumForecastMilestoneView(ForecastMilestoneView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedWeight + parsedPrincipal + parsedBudget;
    }
}
