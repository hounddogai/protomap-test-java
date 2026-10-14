package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationExceptionViews {
    private AllocationExceptionViews() {}

    public static AllocationExceptionView toAllocationExceptionView(AllocationException item) {
        return new AllocationExceptionView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getPriority()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationExceptionView> toAllocationExceptionViews(List<AllocationException> items) {
        List<AllocationExceptionView> views = new ArrayList<>();
        for (AllocationException item : items) {
            views.add(toAllocationExceptionView(item));
        }
        return views;
    }

    public static double sumAllocationExceptionView(AllocationExceptionView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedBudget + (double) parsedCreatedAt + (double) parsedPriority;
    }
}
