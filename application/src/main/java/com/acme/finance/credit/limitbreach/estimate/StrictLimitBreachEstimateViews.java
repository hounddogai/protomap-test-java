package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictLimitBreachEstimateViews {
    private StrictLimitBreachEstimateViews() {}

    public static StrictLimitBreachEstimateView toStrictLimitBreachEstimateView(StrictLimitBreachEstimate item) {
        return new StrictLimitBreachEstimateView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getOwnerId(),
                Integer.toString(item.getUpdatedAt()),
                item.getExternalRef(),
                item.getEntityCode(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getRetries()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictLimitBreachEstimateView> toStrictLimitBreachEstimateViews(List<StrictLimitBreachEstimate> items) {
        List<StrictLimitBreachEstimateView> views = new ArrayList<>();
        for (StrictLimitBreachEstimate item : items) {
            views.add(toStrictLimitBreachEstimateView(item));
        }
        return views;
    }

    public static double sumStrictLimitBreachEstimateView(StrictLimitBreachEstimateView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedExposure + parsedCeiling + (double) parsedUpdatedAt;
    }
}
