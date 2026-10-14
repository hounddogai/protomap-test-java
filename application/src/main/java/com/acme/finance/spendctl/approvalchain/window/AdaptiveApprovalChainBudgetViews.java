package com.acme.finance.spendctl.approvalchain.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveApprovalChainBudgetViews {
    private AdaptiveApprovalChainBudgetViews() {}

    public static AdaptiveApprovalChainBudgetView toAdaptiveApprovalChainBudgetView(AdaptiveApprovalChainBudget item) {
        return new AdaptiveApprovalChainBudgetView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getRetries()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveApprovalChainBudgetView> toAdaptiveApprovalChainBudgetViews(List<AdaptiveApprovalChainBudget> items) {
        List<AdaptiveApprovalChainBudgetView> views = new ArrayList<>();
        for (AdaptiveApprovalChainBudget item : items) {
            views.add(toAdaptiveApprovalChainBudgetView(item));
        }
        return views;
    }

    public static double sumAdaptiveApprovalChainBudgetView(AdaptiveApprovalChainBudgetView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedWindowDays + (double) parsedRetries + parsedTaxRate;
    }
}
