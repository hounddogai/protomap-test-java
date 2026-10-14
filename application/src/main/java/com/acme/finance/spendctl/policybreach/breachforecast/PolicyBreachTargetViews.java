package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachTargetViews {
    private PolicyBreachTargetViews() {}

    public static PolicyBreachTargetView toPolicyBreachTargetView(PolicyBreachTarget item) {
        return new PolicyBreachTargetView(
                item.getCode(),
                item.getName(),
                item.getDescription(),
                String.valueOf(item.isApproved()),
                item.getEntityCode(),
                Text.truncate(item.getTimezone(), 120),
                Integer.toString(item.getCreatedAt()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachTargetView> toPolicyBreachTargetViews(List<PolicyBreachTarget> items) {
        List<PolicyBreachTargetView> views = new ArrayList<>();
        for (PolicyBreachTarget item : items) {
            views.add(toPolicyBreachTargetView(item));
        }
        return views;
    }

    public static double sumPolicyBreachTargetView(PolicyBreachTargetView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedCreatedAt + parsedThreshold;
    }
}
