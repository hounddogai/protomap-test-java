package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalPlanVersionPreferenceViews {
    private GlobalPlanVersionPreferenceViews() {}

    public static GlobalPlanVersionPreferenceView toGlobalPlanVersionPreferenceView(GlobalPlanVersionPreference item) {
        return new GlobalPlanVersionPreferenceView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getDescription(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalPlanVersionPreferenceView> toGlobalPlanVersionPreferenceViews(List<GlobalPlanVersionPreference> items) {
        List<GlobalPlanVersionPreferenceView> views = new ArrayList<>();
        for (GlobalPlanVersionPreference item : items) {
            views.add(toGlobalPlanVersionPreferenceView(item));
        }
        return views;
    }

    public static double sumGlobalPlanVersionPreferenceView(GlobalPlanVersionPreferenceView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedRetries + (double) parsedBatchSize + parsedAmount;
    }
}
