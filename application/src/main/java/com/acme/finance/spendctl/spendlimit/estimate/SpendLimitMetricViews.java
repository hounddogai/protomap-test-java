package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitMetricViews {
    private SpendLimitMetricViews() {}

    public static SpendLimitMetricView toSpendLimitMetricView(SpendLimitMetric item) {
        return new SpendLimitMetricView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getLedgerCode(), 120),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitMetricView> toSpendLimitMetricViews(List<SpendLimitMetric> items) {
        List<SpendLimitMetricView> views = new ArrayList<>();
        for (SpendLimitMetric item : items) {
            views.add(toSpendLimitMetricView(item));
        }
        return views;
    }

    public static double sumSpendLimitMetricView(SpendLimitMetricView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedMargin;
    }
}
