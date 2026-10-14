package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackReconciliationCycleViews {
    private FallbackReconciliationCycleViews() {}

    public static FallbackReconciliationCycleView toFallbackReconciliationCycleView(FallbackReconciliationCycle item) {
        return new FallbackReconciliationCycleView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackReconciliationCycleView> toFallbackReconciliationCycleViews(List<FallbackReconciliationCycle> items) {
        List<FallbackReconciliationCycleView> views = new ArrayList<>();
        for (FallbackReconciliationCycle item : items) {
            views.add(toFallbackReconciliationCycleView(item));
        }
        return views;
    }

    public static double sumFallbackReconciliationCycleView(FallbackReconciliationCycleView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedThreshold + parsedMaximum;
    }
}
