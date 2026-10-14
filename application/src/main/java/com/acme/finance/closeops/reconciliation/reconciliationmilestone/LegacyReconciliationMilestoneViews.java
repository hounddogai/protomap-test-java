package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyReconciliationMilestoneViews {
    private LegacyReconciliationMilestoneViews() {}

    public static LegacyReconciliationMilestoneView toLegacyReconciliationMilestoneView(LegacyReconciliationMilestone item) {
        return new LegacyReconciliationMilestoneView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getInvoiceRef(), 120),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getEndsAt()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyReconciliationMilestoneView> toLegacyReconciliationMilestoneViews(List<LegacyReconciliationMilestone> items) {
        List<LegacyReconciliationMilestoneView> views = new ArrayList<>();
        for (LegacyReconciliationMilestone item : items) {
            views.add(toLegacyReconciliationMilestoneView(item));
        }
        return views;
    }

    public static double sumLegacyReconciliationMilestoneView(LegacyReconciliationMilestoneView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedMargin + (double) parsedTenorDays + (double) parsedRetries;
    }
}
