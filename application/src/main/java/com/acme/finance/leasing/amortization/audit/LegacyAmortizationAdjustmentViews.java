package com.acme.finance.leasing.amortization.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAmortizationAdjustmentViews {
    private LegacyAmortizationAdjustmentViews() {}

    public static LegacyAmortizationAdjustmentView toLegacyAmortizationAdjustmentView(LegacyAmortizationAdjustment item) {
        return new LegacyAmortizationAdjustmentView(
                item.getCode(),
                item.getLabel(),
                item.getReviewer(),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAmortizationAdjustmentView> toLegacyAmortizationAdjustmentViews(List<LegacyAmortizationAdjustment> items) {
        List<LegacyAmortizationAdjustmentView> views = new ArrayList<>();
        for (LegacyAmortizationAdjustment item : items) {
            views.add(toLegacyAmortizationAdjustmentView(item));
        }
        return views;
    }

    public static double sumLegacyAmortizationAdjustmentView(LegacyAmortizationAdjustmentView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedCost + (double) parsedLimit + parsedApprovalLimit;
    }
}
