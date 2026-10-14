package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachProfileViews {
    private PolicyBreachProfileViews() {}

    public static PolicyBreachProfileView toPolicyBreachProfileView(PolicyBreachProfile item) {
        return new PolicyBreachProfileView(
                item.getCode(),
                item.getTitle(),
                item.getExternalRef(),
                Integer.toString(item.getTenorDays()),
                item.getLocale(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachProfileView> toPolicyBreachProfileViews(List<PolicyBreachProfile> items) {
        List<PolicyBreachProfileView> views = new ArrayList<>();
        for (PolicyBreachProfile item : items) {
            views.add(toPolicyBreachProfileView(item));
        }
        return views;
    }

    public static double sumPolicyBreachProfileView(PolicyBreachProfileView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedTenorDays + (double) parsedPriority + parsedFloorValue;
    }
}
