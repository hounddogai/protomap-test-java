package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationAssignmentViews {
    private AllocationAssignmentViews() {}

    public static AllocationAssignmentView toAllocationAssignmentView(AllocationAssignment item) {
        return new AllocationAssignmentView(
                item.getCode(),
                item.getTitle(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getGraceDays()),
                item.getDescription(),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationAssignmentView> toAllocationAssignmentViews(List<AllocationAssignment> items) {
        List<AllocationAssignmentView> views = new ArrayList<>();
        for (AllocationAssignment item : items) {
            views.add(toAllocationAssignmentView(item));
        }
        return views;
    }

    public static double sumAllocationAssignmentView(AllocationAssignmentView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedApprovalLimit + (double) parsedGraceDays + parsedPrincipal;
    }
}
