package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCollateralClaimViews {
    private AdaptiveCollateralClaimViews() {}

    public static AdaptiveCollateralClaimView toAdaptiveCollateralClaimView(AdaptiveCollateralClaim item) {
        return new AdaptiveCollateralClaimView(
                item.getCode(),
                item.getTitle(),
                item.getFiscalPeriod(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCollateralClaimView> toAdaptiveCollateralClaimViews(List<AdaptiveCollateralClaim> items) {
        List<AdaptiveCollateralClaimView> views = new ArrayList<>();
        for (AdaptiveCollateralClaim item : items) {
            views.add(toAdaptiveCollateralClaimView(item));
        }
        return views;
    }

    public static double sumAdaptiveCollateralClaimView(AdaptiveCollateralClaimView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedWindowDays;
    }
}
