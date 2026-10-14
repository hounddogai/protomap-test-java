package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalReconciliationSummaryViews {
    private GlobalReconciliationSummaryViews() {}

    public static GlobalReconciliationSummaryView toGlobalReconciliationSummaryView(GlobalReconciliationSummary item) {
        return new GlobalReconciliationSummaryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getUnit(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalReconciliationSummaryView> toGlobalReconciliationSummaryViews(List<GlobalReconciliationSummary> items) {
        List<GlobalReconciliationSummaryView> views = new ArrayList<>();
        for (GlobalReconciliationSummary item : items) {
            views.add(toGlobalReconciliationSummaryView(item));
        }
        return views;
    }

    public static double sumGlobalReconciliationSummaryView(GlobalReconciliationSummaryView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedExposure + parsedCeiling;
    }
}
