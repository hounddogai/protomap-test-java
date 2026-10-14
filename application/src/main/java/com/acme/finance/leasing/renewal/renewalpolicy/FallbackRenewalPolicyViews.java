package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackRenewalPolicyViews {
    private FallbackRenewalPolicyViews() {}

    public static FallbackRenewalPolicyView toFallbackRenewalPolicyView(FallbackRenewalPolicy item) {
        return new FallbackRenewalPolicyView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getTimezone(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackRenewalPolicyView> toFallbackRenewalPolicyViews(List<FallbackRenewalPolicy> items) {
        List<FallbackRenewalPolicyView> views = new ArrayList<>();
        for (FallbackRenewalPolicy item : items) {
            views.add(toFallbackRenewalPolicyView(item));
        }
        return views;
    }

    public static double sumFallbackRenewalPolicyView(FallbackRenewalPolicyView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedAttempts + parsedCost + parsedFloorValue;
    }
}
