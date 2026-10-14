package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachPolicyViews {
    private LimitBreachPolicyViews() {}

    public static LimitBreachPolicyView toLimitBreachPolicyView(LimitBreachPolicy item) {
        return new LimitBreachPolicyView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachPolicyView> toLimitBreachPolicyViews(List<LimitBreachPolicy> items) {
        List<LimitBreachPolicyView> views = new ArrayList<>();
        for (LimitBreachPolicy item : items) {
            views.add(toLimitBreachPolicyView(item));
        }
        return views;
    }

    public static double sumLimitBreachPolicyView(LimitBreachPolicyView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedScore + parsedExposure + parsedThreshold;
    }
}
