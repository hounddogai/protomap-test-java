package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualReconciliationBaselineViews {
    private ManualReconciliationBaselineViews() {}

    public static ManualReconciliationBaselineView toManualReconciliationBaselineView(ManualReconciliationBaseline item) {
        return new ManualReconciliationBaselineView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getCategory(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualReconciliationBaselineView> toManualReconciliationBaselineViews(List<ManualReconciliationBaseline> items) {
        List<ManualReconciliationBaselineView> views = new ArrayList<>();
        for (ManualReconciliationBaseline item : items) {
            views.add(toManualReconciliationBaselineView(item));
        }
        return views;
    }

    public static double sumManualReconciliationBaselineView(ManualReconciliationBaselineView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
