package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalApprovalChainAdjustmentViews {
    private GlobalApprovalChainAdjustmentViews() {}

    public static GlobalApprovalChainAdjustmentView toGlobalApprovalChainAdjustmentView(GlobalApprovalChainAdjustment item) {
        return new GlobalApprovalChainAdjustmentView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalApprovalChainAdjustmentView> toGlobalApprovalChainAdjustmentViews(List<GlobalApprovalChainAdjustment> items) {
        List<GlobalApprovalChainAdjustmentView> views = new ArrayList<>();
        for (GlobalApprovalChainAdjustment item : items) {
            views.add(toGlobalApprovalChainAdjustmentView(item));
        }
        return views;
    }

    public static double sumGlobalApprovalChainAdjustmentView(GlobalApprovalChainAdjustmentView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedBudget + parsedAmount;
    }
}
