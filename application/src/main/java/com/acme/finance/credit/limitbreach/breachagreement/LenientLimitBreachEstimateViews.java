package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientLimitBreachEstimateViews {
    private LenientLimitBreachEstimateViews() {}

    public static LenientLimitBreachEstimateView toLenientLimitBreachEstimateView(LenientLimitBreachEstimate item) {
        return new LenientLimitBreachEstimateView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getRetries()),
                item.getOwnerId(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientLimitBreachEstimateView> toLenientLimitBreachEstimateViews(List<LenientLimitBreachEstimate> items) {
        List<LenientLimitBreachEstimateView> views = new ArrayList<>();
        for (LenientLimitBreachEstimate item : items) {
            views.add(toLenientLimitBreachEstimateView(item));
        }
        return views;
    }

    public static double sumLenientLimitBreachEstimateView(LenientLimitBreachEstimateView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedAttempts + (double) parsedRetries;
    }
}
