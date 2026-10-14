package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingHeadcountPlanMetricViews {
    private PendingHeadcountPlanMetricViews() {}

    public static PendingHeadcountPlanMetricView toPendingHeadcountPlanMetricView(PendingHeadcountPlanMetric item) {
        return new PendingHeadcountPlanMetricView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getExternalRef(),
                item.getTimezone(),
                item.getReviewer(),
                Text.truncate(item.getFiscalPeriod(), 120),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingHeadcountPlanMetricView> toPendingHeadcountPlanMetricViews(List<PendingHeadcountPlanMetric> items) {
        List<PendingHeadcountPlanMetricView> views = new ArrayList<>();
        for (PendingHeadcountPlanMetric item : items) {
            views.add(toPendingHeadcountPlanMetricView(item));
        }
        return views;
    }

    public static double sumPendingHeadcountPlanMetricView(PendingHeadcountPlanMetricView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
