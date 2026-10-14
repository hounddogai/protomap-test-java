package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryNexusQuotaViews {
    private PrimaryNexusQuotaViews() {}

    public static PrimaryNexusQuotaView toPrimaryNexusQuotaView(PrimaryNexusQuota item) {
        return new PrimaryNexusQuotaView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isApproved()),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isPinned()),
                item.getExternalRef(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryNexusQuotaView> toPrimaryNexusQuotaViews(List<PrimaryNexusQuota> items) {
        List<PrimaryNexusQuotaView> views = new ArrayList<>();
        for (PrimaryNexusQuota item : items) {
            views.add(toPrimaryNexusQuotaView(item));
        }
        return views;
    }

    public static double sumPrimaryNexusQuotaView(PrimaryNexusQuotaView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedRetries + (double) parsedCreatedAt + (double) parsedWindowDays;
    }
}
