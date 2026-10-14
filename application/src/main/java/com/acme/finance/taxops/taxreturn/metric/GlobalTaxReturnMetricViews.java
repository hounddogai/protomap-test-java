package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalTaxReturnMetricViews {
    private GlobalTaxReturnMetricViews() {}

    public static GlobalTaxReturnMetricView toGlobalTaxReturnMetricView(GlobalTaxReturnMetric item) {
        return new GlobalTaxReturnMetricView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getExternalRef(), 64),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalTaxReturnMetricView> toGlobalTaxReturnMetricViews(List<GlobalTaxReturnMetric> items) {
        List<GlobalTaxReturnMetricView> views = new ArrayList<>();
        for (GlobalTaxReturnMetric item : items) {
            views.add(toGlobalTaxReturnMetricView(item));
        }
        return views;
    }

    public static double sumGlobalTaxReturnMetricView(GlobalTaxReturnMetricView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedScore + (double) parsedLimit + parsedBudget;
    }
}
