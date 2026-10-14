package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachBatchViews {
    private LimitBreachBatchViews() {}

    public static LimitBreachBatchView toLimitBreachBatchView(LimitBreachBatch item) {
        return new LimitBreachBatchView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachBatchView> toLimitBreachBatchViews(List<LimitBreachBatch> items) {
        List<LimitBreachBatchView> views = new ArrayList<>();
        for (LimitBreachBatch item : items) {
            views.add(toLimitBreachBatchView(item));
        }
        return views;
    }

    public static double sumLimitBreachBatchView(LimitBreachBatchView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedExposure + parsedBudget + (double) parsedValueDate;
    }
}
