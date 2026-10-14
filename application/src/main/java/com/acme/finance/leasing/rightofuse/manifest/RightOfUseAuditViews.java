package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseAuditViews {
    private RightOfUseAuditViews() {}

    public static RightOfUseAuditView toRightOfUseAuditView(RightOfUseAudit item) {
        return new RightOfUseAuditView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isVisible()),
                item.getTimezone(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getAttempts()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseAuditView> toRightOfUseAuditViews(List<RightOfUseAudit> items) {
        List<RightOfUseAuditView> views = new ArrayList<>();
        for (RightOfUseAudit item : items) {
            views.add(toRightOfUseAuditView(item));
        }
        return views;
    }

    public static double sumRightOfUseAuditView(RightOfUseAuditView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedRetries + (double) parsedAttempts;
    }
}
