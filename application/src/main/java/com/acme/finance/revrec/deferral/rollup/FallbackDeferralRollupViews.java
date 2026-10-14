package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackDeferralRollupViews {
    private FallbackDeferralRollupViews() {}

    public static FallbackDeferralRollupView toFallbackDeferralRollupView(FallbackDeferralRollup item) {
        return new FallbackDeferralRollupView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getExternalRef(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackDeferralRollupView> toFallbackDeferralRollupViews(List<FallbackDeferralRollup> items) {
        List<FallbackDeferralRollupView> views = new ArrayList<>();
        for (FallbackDeferralRollup item : items) {
            views.add(toFallbackDeferralRollupView(item));
        }
        return views;
    }

    public static double sumFallbackDeferralRollupView(FallbackDeferralRollupView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedRatio + parsedFxRate + (double) parsedVersion;
    }
}
