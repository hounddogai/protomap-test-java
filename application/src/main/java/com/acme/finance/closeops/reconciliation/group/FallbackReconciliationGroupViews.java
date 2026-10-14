package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackReconciliationGroupViews {
    private FallbackReconciliationGroupViews() {}

    public static FallbackReconciliationGroupView toFallbackReconciliationGroupView(FallbackReconciliationGroup item) {
        return new FallbackReconciliationGroupView(
                item.getCode(),
                item.getName(),
                item.getChecksum(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getUnit(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackReconciliationGroupView> toFallbackReconciliationGroupViews(List<FallbackReconciliationGroup> items) {
        List<FallbackReconciliationGroupView> views = new ArrayList<>();
        for (FallbackReconciliationGroup item : items) {
            views.add(toFallbackReconciliationGroupView(item));
        }
        return views;
    }

    public static double sumFallbackReconciliationGroupView(FallbackReconciliationGroupView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedQuantity + parsedFxRate;
    }
}
