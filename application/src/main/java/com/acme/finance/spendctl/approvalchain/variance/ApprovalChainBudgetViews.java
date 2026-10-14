package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainBudgetViews {
    private ApprovalChainBudgetViews() {}

    public static ApprovalChainBudgetView toApprovalChainBudgetView(ApprovalChainBudget item) {
        return new ApprovalChainBudgetView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainBudgetView> toApprovalChainBudgetViews(List<ApprovalChainBudget> items) {
        List<ApprovalChainBudgetView> views = new ArrayList<>();
        for (ApprovalChainBudget item : items) {
            views.add(toApprovalChainBudgetView(item));
        }
        return views;
    }

    public static double sumApprovalChainBudgetView(ApprovalChainBudgetView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedDiscount + parsedCost + parsedInterestRate;
    }
}
