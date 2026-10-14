package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalReceiptRuleViews {
    private RegionalReceiptRuleViews() {}

    public static RegionalReceiptRuleView toRegionalReceiptRuleView(RegionalReceiptRule item) {
        return new RegionalReceiptRuleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalReceiptRuleView> toRegionalReceiptRuleViews(List<RegionalReceiptRule> items) {
        List<RegionalReceiptRuleView> views = new ArrayList<>();
        for (RegionalReceiptRule item : items) {
            views.add(toRegionalReceiptRuleView(item));
        }
        return views;
    }

    public static double sumRegionalReceiptRuleView(RegionalReceiptRuleView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedCost + (double) parsedAttempts + (double) parsedUpdatedAt;
    }
}
