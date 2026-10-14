package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachAllocationViews {
    private PolicyBreachAllocationViews() {}

    public static PolicyBreachAllocationView toPolicyBreachAllocationView(PolicyBreachAllocation item) {
        return new PolicyBreachAllocationView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getValueDate()),
                item.getContactEmail(),
                item.getChecksum(),
                String.valueOf(item.isVisible()),
                item.getCountry(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachAllocationView> toPolicyBreachAllocationViews(List<PolicyBreachAllocation> items) {
        List<PolicyBreachAllocationView> views = new ArrayList<>();
        for (PolicyBreachAllocation item : items) {
            views.add(toPolicyBreachAllocationView(item));
        }
        return views;
    }

    public static double sumPolicyBreachAllocationView(PolicyBreachAllocationView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return parsedMargin + (double) parsedValueDate + (double) parsedPriority;
    }
}
