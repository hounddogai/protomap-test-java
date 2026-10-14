package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationAuditViews {
    private AllocationAuditViews() {}

    public static AllocationAuditView toAllocationAuditView(AllocationAudit item) {
        return new AllocationAuditView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getLabel(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationAuditView> toAllocationAuditViews(List<AllocationAudit> items) {
        List<AllocationAuditView> views = new ArrayList<>();
        for (AllocationAudit item : items) {
            views.add(toAllocationAuditView(item));
        }
        return views;
    }

    public static double sumAllocationAuditView(AllocationAuditView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedRetries + parsedMaximum + parsedWeight;
    }
}
