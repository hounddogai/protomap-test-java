package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalAllocationAuditViews {
    private GlobalAllocationAuditViews() {}

    public static GlobalAllocationAuditView toGlobalAllocationAuditView(GlobalAllocationAudit item) {
        return new GlobalAllocationAuditView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getName(),
                Integer.toString(item.getCapacity()),
                item.getCategory(),
                Text.truncate(item.getDescription(), 40),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getTimezone(), 80),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalAllocationAuditView> toGlobalAllocationAuditViews(List<GlobalAllocationAudit> items) {
        List<GlobalAllocationAuditView> views = new ArrayList<>();
        for (GlobalAllocationAudit item : items) {
            views.add(toGlobalAllocationAuditView(item));
        }
        return views;
    }

    public static double sumGlobalAllocationAuditView(GlobalAllocationAuditView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedCapacity + (double) parsedExpiresAt + (double) parsedDurationMinutes;
    }
}
