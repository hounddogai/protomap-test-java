package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingAdjustmentViews {
    private WithholdingAdjustmentViews() {}

    public static WithholdingAdjustmentView toWithholdingAdjustmentView(WithholdingAdjustment item) {
        return new WithholdingAdjustmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                item.getCostCenter(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getSegment(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingAdjustmentView> toWithholdingAdjustmentViews(List<WithholdingAdjustment> items) {
        List<WithholdingAdjustmentView> views = new ArrayList<>();
        for (WithholdingAdjustment item : items) {
            views.add(toWithholdingAdjustmentView(item));
        }
        return views;
    }

    public static double sumWithholdingAdjustmentView(WithholdingAdjustmentView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedScore = Double.parseDouble(view.score());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedPriority + parsedScore + parsedTaxRate;
    }
}
