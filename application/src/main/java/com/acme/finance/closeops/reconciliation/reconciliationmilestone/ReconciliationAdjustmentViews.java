package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationAdjustmentViews {
    private ReconciliationAdjustmentViews() {}

    public static ReconciliationAdjustmentView toReconciliationAdjustmentView(ReconciliationAdjustment item) {
        return new ReconciliationAdjustmentView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getCurrency(), 40),
                item.getCounterparty(),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getCostCenter(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationAdjustmentView> toReconciliationAdjustmentViews(List<ReconciliationAdjustment> items) {
        List<ReconciliationAdjustmentView> views = new ArrayList<>();
        for (ReconciliationAdjustment item : items) {
            views.add(toReconciliationAdjustmentView(item));
        }
        return views;
    }

    public static double sumReconciliationAdjustmentView(ReconciliationAdjustmentView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedDiscount + (double) parsedWindowDays;
    }
}
