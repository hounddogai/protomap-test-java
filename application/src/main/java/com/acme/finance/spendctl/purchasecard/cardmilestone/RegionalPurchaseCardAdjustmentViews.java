package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalPurchaseCardAdjustmentViews {
    private RegionalPurchaseCardAdjustmentViews() {}

    public static RegionalPurchaseCardAdjustmentView toRegionalPurchaseCardAdjustmentView(RegionalPurchaseCardAdjustment item) {
        return new RegionalPurchaseCardAdjustmentView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                item.getName(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getEndsAt()),
                item.getSummary(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalPurchaseCardAdjustmentView> toRegionalPurchaseCardAdjustmentViews(List<RegionalPurchaseCardAdjustment> items) {
        List<RegionalPurchaseCardAdjustmentView> views = new ArrayList<>();
        for (RegionalPurchaseCardAdjustment item : items) {
            views.add(toRegionalPurchaseCardAdjustmentView(item));
        }
        return views;
    }

    public static double sumRegionalPurchaseCardAdjustmentView(RegionalPurchaseCardAdjustmentView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedSequence + (double) parsedEndsAt + parsedAmount;
    }
}
