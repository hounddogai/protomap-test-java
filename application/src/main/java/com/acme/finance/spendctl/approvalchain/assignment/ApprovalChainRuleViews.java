package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainRuleViews {
    private ApprovalChainRuleViews() {}

    public static ApprovalChainRuleView toApprovalChainRuleView(ApprovalChainRule item) {
        return new ApprovalChainRuleView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainRuleView> toApprovalChainRuleViews(List<ApprovalChainRule> items) {
        List<ApprovalChainRuleView> views = new ArrayList<>();
        for (ApprovalChainRule item : items) {
            views.add(toApprovalChainRuleView(item));
        }
        return views;
    }

    public static double sumApprovalChainRuleView(ApprovalChainRuleView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCost + (double) parsedTenorDays + parsedCeiling;
    }
}
