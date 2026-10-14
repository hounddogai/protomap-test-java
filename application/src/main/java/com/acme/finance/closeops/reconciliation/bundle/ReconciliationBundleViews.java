package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationBundleViews {
    private ReconciliationBundleViews() {}

    public static ReconciliationBundleView toReconciliationBundleView(ReconciliationBundle item) {
        return new ReconciliationBundleView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationBundleView> toReconciliationBundleViews(List<ReconciliationBundle> items) {
        List<ReconciliationBundleView> views = new ArrayList<>();
        for (ReconciliationBundle item : items) {
            views.add(toReconciliationBundleView(item));
        }
        return views;
    }

    public static double sumReconciliationBundleView(ReconciliationBundleView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return parsedTaxRate + (double) parsedWindowDays + parsedFxRate;
    }
}
