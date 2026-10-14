package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackDeferralOverrideViews {
    private FallbackDeferralOverrideViews() {}

    public static FallbackDeferralOverrideView toFallbackDeferralOverrideView(FallbackDeferralOverride item) {
        return new FallbackDeferralOverrideView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCreatedAt()),
                item.getOwnerId(),
                item.getEntityCode(),
                Integer.toString(item.getExpiresAt()),
                item.getTitle(),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackDeferralOverrideView> toFallbackDeferralOverrideViews(List<FallbackDeferralOverride> items) {
        List<FallbackDeferralOverrideView> views = new ArrayList<>();
        for (FallbackDeferralOverride item : items) {
            views.add(toFallbackDeferralOverrideView(item));
        }
        return views;
    }

    public static double sumFallbackDeferralOverrideView(FallbackDeferralOverrideView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedDurationMinutes + (double) parsedCreatedAt + (double) parsedExpiresAt;
    }
}
