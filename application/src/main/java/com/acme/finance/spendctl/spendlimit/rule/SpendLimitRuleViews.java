package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitRuleViews {
    private SpendLimitRuleViews() {}

    public static SpendLimitRuleView toSpendLimitRuleView(SpendLimitRule item) {
        return new SpendLimitRuleView(
                item.getCode(),
                item.getName(),
                item.getCounterparty(),
                Integer.toString(item.getEndsAt()),
                item.getPhone(),
                Integer.toString(item.getCreatedAt()),
                item.getLocale(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitRuleView> toSpendLimitRuleViews(List<SpendLimitRule> items) {
        List<SpendLimitRuleView> views = new ArrayList<>();
        for (SpendLimitRule item : items) {
            views.add(toSpendLimitRuleView(item));
        }
        return views;
    }

    public static double sumSpendLimitRuleView(SpendLimitRuleView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedEndsAt + (double) parsedCreatedAt + (double) parsedBatchSize;
    }
}
