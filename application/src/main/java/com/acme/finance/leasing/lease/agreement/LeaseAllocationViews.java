package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseAllocationViews {
    private LeaseAllocationViews() {}

    public static LeaseAllocationView toLeaseAllocationView(LeaseAllocation item) {
        return new LeaseAllocationView(
                item.getCode(),
                item.getLabel(),
                item.getExternalRef(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseAllocationView> toLeaseAllocationViews(List<LeaseAllocation> items) {
        List<LeaseAllocationView> views = new ArrayList<>();
        for (LeaseAllocation item : items) {
            views.add(toLeaseAllocationView(item));
        }
        return views;
    }

    public static double sumLeaseAllocationView(LeaseAllocationView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return parsedApprovalLimit + (double) parsedDurationMinutes;
    }
}
