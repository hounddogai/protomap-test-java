package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientReconciliationSummaryViews {
    private LenientReconciliationSummaryViews() {}

    public static LenientReconciliationSummaryView toLenientReconciliationSummaryView(LenientReconciliationSummary item) {
        return new LenientReconciliationSummaryView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientReconciliationSummaryView> toLenientReconciliationSummaryViews(List<LenientReconciliationSummary> items) {
        List<LenientReconciliationSummaryView> views = new ArrayList<>();
        for (LenientReconciliationSummary item : items) {
            views.add(toLenientReconciliationSummaryView(item));
        }
        return views;
    }

    public static double sumLenientReconciliationSummaryView(LenientReconciliationSummaryView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedExposure + (double) parsedRetries + (double) parsedExpiresAt;
    }
}
