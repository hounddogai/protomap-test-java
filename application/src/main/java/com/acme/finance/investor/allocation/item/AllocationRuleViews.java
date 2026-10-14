package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationRuleViews {
    private AllocationRuleViews() {}

    public static AllocationRuleView toAllocationRuleView(AllocationRule item) {
        return new AllocationRuleView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationRuleView> toAllocationRuleViews(List<AllocationRule> items) {
        List<AllocationRuleView> views = new ArrayList<>();
        for (AllocationRule item : items) {
            views.add(toAllocationRuleView(item));
        }
        return views;
    }

    public static double sumAllocationRuleView(AllocationRuleView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedWindowDays + parsedPrincipal + parsedApprovalLimit;
    }
}
