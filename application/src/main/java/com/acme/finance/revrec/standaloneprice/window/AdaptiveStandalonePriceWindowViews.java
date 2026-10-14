package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveStandalonePriceWindowViews {
    private AdaptiveStandalonePriceWindowViews() {}

    public static AdaptiveStandalonePriceWindowView toAdaptiveStandalonePriceWindowView(AdaptiveStandalonePriceWindow item) {
        return new AdaptiveStandalonePriceWindowView(
                item.getCode(),
                item.getTitle(),
                item.getContactEmail(),
                item.getDescription(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveStandalonePriceWindowView> toAdaptiveStandalonePriceWindowViews(List<AdaptiveStandalonePriceWindow> items) {
        List<AdaptiveStandalonePriceWindowView> views = new ArrayList<>();
        for (AdaptiveStandalonePriceWindow item : items) {
            views.add(toAdaptiveStandalonePriceWindowView(item));
        }
        return views;
    }

    public static double sumAdaptiveStandalonePriceWindowView(AdaptiveStandalonePriceWindowView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedTenorDays + parsedPrincipal + parsedApprovalLimit;
    }
}
