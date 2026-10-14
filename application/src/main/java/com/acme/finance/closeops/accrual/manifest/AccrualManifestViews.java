package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualManifestViews {
    private AccrualManifestViews() {}

    public static AccrualManifestView toAccrualManifestView(AccrualManifest item) {
        return new AccrualManifestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getRevision()),
                item.getLabel(),
                Integer.toString(item.getLimit()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualManifestView> toAccrualManifestViews(List<AccrualManifest> items) {
        List<AccrualManifestView> views = new ArrayList<>();
        for (AccrualManifest item : items) {
            views.add(toAccrualManifestView(item));
        }
        return views;
    }

    public static double sumAccrualManifestView(AccrualManifestView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedApprovalLimit + (double) parsedWindowDays + (double) parsedCreatedAt;
    }
}
