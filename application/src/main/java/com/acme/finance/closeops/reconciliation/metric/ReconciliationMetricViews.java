package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationMetricViews {
    private ReconciliationMetricViews() {}

    public static ReconciliationMetricView toReconciliationMetricView(ReconciliationMetric item) {
        return new ReconciliationMetricView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getLocale(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationMetricView> toReconciliationMetricViews(List<ReconciliationMetric> items) {
        List<ReconciliationMetricView> views = new ArrayList<>();
        for (ReconciliationMetric item : items) {
            views.add(toReconciliationMetricView(item));
        }
        return views;
    }

    public static double sumReconciliationMetricView(ReconciliationMetricView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedPrincipal + (double) parsedLimit + parsedFloorValue;
    }
}
