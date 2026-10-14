package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedRenewalOverrideViews {
    private WeightedRenewalOverrideViews() {}

    public static WeightedRenewalOverrideView toWeightedRenewalOverrideView(WeightedRenewalOverride item) {
        return new WeightedRenewalOverrideView(
                item.getCode(),
                item.getName(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getOwnerId(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedRenewalOverrideView> toWeightedRenewalOverrideViews(List<WeightedRenewalOverride> items) {
        List<WeightedRenewalOverrideView> views = new ArrayList<>();
        for (WeightedRenewalOverride item : items) {
            views.add(toWeightedRenewalOverrideView(item));
        }
        return views;
    }

    public static double sumWeightedRenewalOverrideView(WeightedRenewalOverrideView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedInterestRate;
    }
}
