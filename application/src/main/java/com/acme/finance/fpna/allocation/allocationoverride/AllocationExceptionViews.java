package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationExceptionViews {
    private AllocationExceptionViews() {}

    public static AllocationExceptionView toAllocationExceptionView(AllocationException item) {
        return new AllocationExceptionView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getContactEmail(), 64),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getExpiresAt()),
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
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedStartsAt + (double) parsedTenorDays + (double) parsedAttempts;
    }
}
