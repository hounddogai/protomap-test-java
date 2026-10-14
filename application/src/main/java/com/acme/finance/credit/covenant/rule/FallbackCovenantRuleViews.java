package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackCovenantRuleViews {
    private FallbackCovenantRuleViews() {}

    public static FallbackCovenantRuleView toFallbackCovenantRuleView(FallbackCovenantRule item) {
        return new FallbackCovenantRuleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                item.getLedgerCode(),
                item.getRegion(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getDescription(),
                item.getFiscalPeriod(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackCovenantRuleView> toFallbackCovenantRuleViews(List<FallbackCovenantRule> items) {
        List<FallbackCovenantRuleView> views = new ArrayList<>();
        for (FallbackCovenantRule item : items) {
            views.add(toFallbackCovenantRuleView(item));
        }
        return views;
    }

    public static double sumFallbackCovenantRuleView(FallbackCovenantRuleView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedQuantity + parsedCost + (double) parsedExpiresAt;
    }
}
