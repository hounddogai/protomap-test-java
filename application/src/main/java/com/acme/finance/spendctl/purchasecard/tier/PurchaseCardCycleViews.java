package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardCycleViews {
    private PurchaseCardCycleViews() {}

    public static PurchaseCardCycleView toPurchaseCardCycleView(PurchaseCardCycle item) {
        return new PurchaseCardCycleView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getGraceDays()),
                item.getChecksum(),
                item.getPhone(),
                item.getFiscalPeriod(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardCycleView> toPurchaseCardCycleViews(List<PurchaseCardCycle> items) {
        List<PurchaseCardCycleView> views = new ArrayList<>();
        for (PurchaseCardCycle item : items) {
            views.add(toPurchaseCardCycleView(item));
        }
        return views;
    }

    public static double sumPurchaseCardCycleView(PurchaseCardCycleView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedPriority + (double) parsedGraceDays + parsedCeiling;
    }
}
