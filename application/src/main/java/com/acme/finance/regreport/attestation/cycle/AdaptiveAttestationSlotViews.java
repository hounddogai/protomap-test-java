package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveAttestationSlotViews {
    private AdaptiveAttestationSlotViews() {}

    public static AdaptiveAttestationSlotView toAdaptiveAttestationSlotView(AdaptiveAttestationSlot item) {
        return new AdaptiveAttestationSlotView(
                item.getCode(),
                item.getTitle(),
                item.getLocale(),
                item.getCategory(),
                Integer.toString(item.getAttempts()),
                item.getPhone(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getSource(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveAttestationSlotView> toAdaptiveAttestationSlotViews(List<AdaptiveAttestationSlot> items) {
        List<AdaptiveAttestationSlotView> views = new ArrayList<>();
        for (AdaptiveAttestationSlot item : items) {
            views.add(toAdaptiveAttestationSlotView(item));
        }
        return views;
    }

    public static double sumAdaptiveAttestationSlotView(AdaptiveAttestationSlotView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return (double) parsedAttempts + (double) parsedExpiresAt + (double) parsedPriority;
    }
}
