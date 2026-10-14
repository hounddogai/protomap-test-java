package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptivePerformanceObligationClaimViews {
    private AdaptivePerformanceObligationClaimViews() {}

    public static AdaptivePerformanceObligationClaimView toAdaptivePerformanceObligationClaimView(AdaptivePerformanceObligationClaim item) {
        return new AdaptivePerformanceObligationClaimView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getRegion(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptivePerformanceObligationClaimView> toAdaptivePerformanceObligationClaimViews(List<AdaptivePerformanceObligationClaim> items) {
        List<AdaptivePerformanceObligationClaimView> views = new ArrayList<>();
        for (AdaptivePerformanceObligationClaim item : items) {
            views.add(toAdaptivePerformanceObligationClaimView(item));
        }
        return views;
    }

    public static double sumAdaptivePerformanceObligationClaimView(AdaptivePerformanceObligationClaimView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedRate + (double) parsedTenorDays;
    }
}
