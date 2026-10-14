package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalPurchaseCardQuotaViews {
    private GlobalPurchaseCardQuotaViews() {}

    public static GlobalPurchaseCardQuotaView toGlobalPurchaseCardQuotaView(GlobalPurchaseCardQuota item) {
        return new GlobalPurchaseCardQuotaView(
                item.getCode(),
                item.getName(),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getRetries()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalPurchaseCardQuotaView> toGlobalPurchaseCardQuotaViews(List<GlobalPurchaseCardQuota> items) {
        List<GlobalPurchaseCardQuotaView> views = new ArrayList<>();
        for (GlobalPurchaseCardQuota item : items) {
            views.add(toGlobalPurchaseCardQuotaView(item));
        }
        return views;
    }

    public static double sumGlobalPurchaseCardQuotaView(GlobalPurchaseCardQuotaView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return (double) parsedSequence + parsedCeiling + parsedMaximum;
    }
}
