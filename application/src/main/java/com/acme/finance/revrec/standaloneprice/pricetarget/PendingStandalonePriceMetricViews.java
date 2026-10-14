package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingStandalonePriceMetricViews {
    private PendingStandalonePriceMetricViews() {}

    public static PendingStandalonePriceMetricView toPendingStandalonePriceMetricView(PendingStandalonePriceMetric item) {
        return new PendingStandalonePriceMetricView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getCostCenter(),
                item.getUnit(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingStandalonePriceMetricView> toPendingStandalonePriceMetricViews(List<PendingStandalonePriceMetric> items) {
        List<PendingStandalonePriceMetricView> views = new ArrayList<>();
        for (PendingStandalonePriceMetric item : items) {
            views.add(toPendingStandalonePriceMetricView(item));
        }
        return views;
    }

    public static double sumPendingStandalonePriceMetricView(PendingStandalonePriceMetricView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedBudget;
    }
}
