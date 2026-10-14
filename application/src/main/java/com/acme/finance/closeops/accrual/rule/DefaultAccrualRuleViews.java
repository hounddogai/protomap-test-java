package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultAccrualRuleViews {
    private DefaultAccrualRuleViews() {}

    public static DefaultAccrualRuleView toDefaultAccrualRuleView(DefaultAccrualRule item) {
        return new DefaultAccrualRuleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultAccrualRuleView> toDefaultAccrualRuleViews(List<DefaultAccrualRule> items) {
        List<DefaultAccrualRuleView> views = new ArrayList<>();
        for (DefaultAccrualRule item : items) {
            views.add(toDefaultAccrualRuleView(item));
        }
        return views;
    }

    public static double sumDefaultAccrualRuleView(DefaultAccrualRuleView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return parsedApprovalLimit + parsedCeiling + (double) parsedTenorDays;
    }
}
