package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveSweepPolicyViews {
    private AdaptiveSweepPolicyViews() {}

    public static AdaptiveSweepPolicyView toAdaptiveSweepPolicyView(AdaptiveSweepPolicy item) {
        return new AdaptiveSweepPolicyView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getLimit()),
                item.getPhone(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveSweepPolicyView> toAdaptiveSweepPolicyViews(List<AdaptiveSweepPolicy> items) {
        List<AdaptiveSweepPolicyView> views = new ArrayList<>();
        for (AdaptiveSweepPolicy item : items) {
            views.add(toAdaptiveSweepPolicyView(item));
        }
        return views;
    }

    public static double sumAdaptiveSweepPolicyView(AdaptiveSweepPolicyView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedAmount + (double) parsedLimit + (double) parsedCapacity;
    }
}
