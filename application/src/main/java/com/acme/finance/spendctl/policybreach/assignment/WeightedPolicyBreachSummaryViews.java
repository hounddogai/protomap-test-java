package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPolicyBreachSummaryViews {
    private WeightedPolicyBreachSummaryViews() {}

    public static WeightedPolicyBreachSummaryView toWeightedPolicyBreachSummaryView(WeightedPolicyBreachSummary item) {
        return new WeightedPolicyBreachSummaryView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.isPinned()),
                item.getSummary(),
                Text.truncate(item.getChecksum(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPolicyBreachSummaryView> toWeightedPolicyBreachSummaryViews(List<WeightedPolicyBreachSummary> items) {
        List<WeightedPolicyBreachSummaryView> views = new ArrayList<>();
        for (WeightedPolicyBreachSummary item : items) {
            views.add(toWeightedPolicyBreachSummaryView(item));
        }
        return views;
    }

    public static double sumWeightedPolicyBreachSummaryView(WeightedPolicyBreachSummaryView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedPriority + parsedFloorValue + (double) parsedBatchSize;
    }
}
