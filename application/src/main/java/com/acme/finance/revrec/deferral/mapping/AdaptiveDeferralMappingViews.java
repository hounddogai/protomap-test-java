package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveDeferralMappingViews {
    private AdaptiveDeferralMappingViews() {}

    public static AdaptiveDeferralMappingView toAdaptiveDeferralMappingView(AdaptiveDeferralMapping item) {
        return new AdaptiveDeferralMappingView(
                item.getCode(),
                item.getName(),
                item.getLedgerCode(),
                item.getCountry(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveDeferralMappingView> toAdaptiveDeferralMappingViews(List<AdaptiveDeferralMapping> items) {
        List<AdaptiveDeferralMappingView> views = new ArrayList<>();
        for (AdaptiveDeferralMapping item : items) {
            views.add(toAdaptiveDeferralMappingView(item));
        }
        return views;
    }

    public static double sumAdaptiveDeferralMappingView(AdaptiveDeferralMappingView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedPrincipal + parsedFloorValue;
    }
}
