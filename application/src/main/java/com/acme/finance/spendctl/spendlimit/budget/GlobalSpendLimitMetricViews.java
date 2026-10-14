package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSpendLimitMetricViews {
    private GlobalSpendLimitMetricViews() {}

    public static GlobalSpendLimitMetricView toGlobalSpendLimitMetricView(GlobalSpendLimitMetric item) {
        return new GlobalSpendLimitMetricView(
                item.getCode(),
                item.getLabel(),
                item.getSource(),
                Integer.toString(item.getUpdatedAt()),
                item.getCurrency(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getRegion(), 80),
                Integer.toString(item.getRevision()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalSpendLimitMetricView> toGlobalSpendLimitMetricViews(List<GlobalSpendLimitMetric> items) {
        List<GlobalSpendLimitMetricView> views = new ArrayList<>();
        for (GlobalSpendLimitMetric item : items) {
            views.add(toGlobalSpendLimitMetricView(item));
        }
        return views;
    }

    public static double sumGlobalSpendLimitMetricView(GlobalSpendLimitMetricView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedUpdatedAt + parsedExposure + (double) parsedRevision;
    }
}
