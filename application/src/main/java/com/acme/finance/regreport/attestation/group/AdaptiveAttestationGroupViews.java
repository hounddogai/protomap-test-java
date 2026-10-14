package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveAttestationGroupViews {
    private AdaptiveAttestationGroupViews() {}

    public static AdaptiveAttestationGroupView toAdaptiveAttestationGroupView(AdaptiveAttestationGroup item) {
        return new AdaptiveAttestationGroupView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveAttestationGroupView> toAdaptiveAttestationGroupViews(List<AdaptiveAttestationGroup> items) {
        List<AdaptiveAttestationGroupView> views = new ArrayList<>();
        for (AdaptiveAttestationGroup item : items) {
            views.add(toAdaptiveAttestationGroupView(item));
        }
        return views;
    }

    public static double sumAdaptiveAttestationGroupView(AdaptiveAttestationGroupView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedUpdatedAt + (double) parsedBookingDate + (double) parsedVersion;
    }
}
