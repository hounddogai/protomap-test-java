package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationPolicyViews {
    private AllocationPolicyViews() {}

    public static AllocationPolicyView toAllocationPolicyView(AllocationPolicy item) {
        return new AllocationPolicyView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationPolicyView> toAllocationPolicyViews(List<AllocationPolicy> items) {
        List<AllocationPolicyView> views = new ArrayList<>();
        for (AllocationPolicy item : items) {
            views.add(toAllocationPolicyView(item));
        }
        return views;
    }

    public static double sumAllocationPolicyView(AllocationPolicyView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedBudget + parsedPrincipal;
    }
}
