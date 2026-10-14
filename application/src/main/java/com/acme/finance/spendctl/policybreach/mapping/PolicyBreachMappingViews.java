package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachMappingViews {
    private PolicyBreachMappingViews() {}

    public static PolicyBreachMappingView toPolicyBreachMappingView(PolicyBreachMapping item) {
        return new PolicyBreachMappingView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachMappingView> toPolicyBreachMappingViews(List<PolicyBreachMapping> items) {
        List<PolicyBreachMappingView> views = new ArrayList<>();
        for (PolicyBreachMapping item : items) {
            views.add(toPolicyBreachMappingView(item));
        }
        return views;
    }

    public static double sumPolicyBreachMappingView(PolicyBreachMappingView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedBudget + (double) parsedLimit + parsedCost;
    }
}
