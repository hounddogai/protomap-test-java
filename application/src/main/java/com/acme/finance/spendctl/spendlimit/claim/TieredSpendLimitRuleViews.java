package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredSpendLimitRuleViews {
    private TieredSpendLimitRuleViews() {}

    public static TieredSpendLimitRuleView toTieredSpendLimitRuleView(TieredSpendLimitRule item) {
        return new TieredSpendLimitRuleView(
                item.getCode(),
                item.getName(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getCapacity()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredSpendLimitRuleView> toTieredSpendLimitRuleViews(List<TieredSpendLimitRule> items) {
        List<TieredSpendLimitRuleView> views = new ArrayList<>();
        for (TieredSpendLimitRule item : items) {
            views.add(toTieredSpendLimitRuleView(item));
        }
        return views;
    }

    public static double sumTieredSpendLimitRuleView(TieredSpendLimitRuleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return parsedInterestRate + parsedAmount + parsedTaxRate;
    }
}
