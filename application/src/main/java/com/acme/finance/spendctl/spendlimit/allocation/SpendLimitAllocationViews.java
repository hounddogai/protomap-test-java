package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitAllocationViews {
    private SpendLimitAllocationViews() {}

    public static SpendLimitAllocationView toSpendLimitAllocationView(SpendLimitAllocation item) {
        return new SpendLimitAllocationView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitAllocationView> toSpendLimitAllocationViews(List<SpendLimitAllocation> items) {
        List<SpendLimitAllocationView> views = new ArrayList<>();
        for (SpendLimitAllocation item : items) {
            views.add(toSpendLimitAllocationView(item));
        }
        return views;
    }

    public static double sumSpendLimitAllocationView(SpendLimitAllocationView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedRetries + (double) parsedLimit + (double) parsedPriority;
    }
}
