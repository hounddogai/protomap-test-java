package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPolicyBreachMetricViews {
    private WeightedPolicyBreachMetricViews() {}

    public static WeightedPolicyBreachMetricView toWeightedPolicyBreachMetricView(WeightedPolicyBreachMetric item) {
        return new WeightedPolicyBreachMetricView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.valueOf(item.isActive()),
                Text.truncate(item.getSegment(), 40),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getInvoiceRef(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPolicyBreachMetricView> toWeightedPolicyBreachMetricViews(List<WeightedPolicyBreachMetric> items) {
        List<WeightedPolicyBreachMetricView> views = new ArrayList<>();
        for (WeightedPolicyBreachMetric item : items) {
            views.add(toWeightedPolicyBreachMetricView(item));
        }
        return views;
    }

    public static double sumWeightedPolicyBreachMetricView(WeightedPolicyBreachMetricView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedWeight + parsedRate;
    }
}
