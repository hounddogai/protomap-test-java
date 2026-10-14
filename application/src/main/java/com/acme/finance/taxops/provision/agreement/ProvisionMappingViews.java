package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionMappingViews {
    private ProvisionMappingViews() {}

    public static ProvisionMappingView toProvisionMappingView(ProvisionMapping item) {
        return new ProvisionMappingView(
                item.getCode(),
                item.getName(),
                item.getGlAccount(),
                item.getChecksum(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionMappingView> toProvisionMappingViews(List<ProvisionMapping> items) {
        List<ProvisionMappingView> views = new ArrayList<>();
        for (ProvisionMapping item : items) {
            views.add(toProvisionMappingView(item));
        }
        return views;
    }

    public static double sumProvisionMappingView(ProvisionMappingView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedPrincipal + parsedDiscount + parsedMargin;
    }
}
