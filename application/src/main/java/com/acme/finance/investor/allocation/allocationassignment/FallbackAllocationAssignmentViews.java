package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackAllocationAssignmentViews {
    private FallbackAllocationAssignmentViews() {}

    public static FallbackAllocationAssignmentView toFallbackAllocationAssignmentView(FallbackAllocationAssignment item) {
        return new FallbackAllocationAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getRetries()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackAllocationAssignmentView> toFallbackAllocationAssignmentViews(List<FallbackAllocationAssignment> items) {
        List<FallbackAllocationAssignmentView> views = new ArrayList<>();
        for (FallbackAllocationAssignment item : items) {
            views.add(toFallbackAllocationAssignmentView(item));
        }
        return views;
    }

    public static double sumFallbackAllocationAssignmentView(FallbackAllocationAssignmentView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedRetries + parsedTaxRate + parsedPrincipal;
    }
}
