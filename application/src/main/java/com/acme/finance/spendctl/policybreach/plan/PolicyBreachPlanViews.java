package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachPlanViews {
    private PolicyBreachPlanViews() {}

    public static PolicyBreachPlanView toPolicyBreachPlanView(PolicyBreachPlan item) {
        return new PolicyBreachPlanView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getWindowDays()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getInvoiceRef(),
                item.getFiscalPeriod(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachPlanView> toPolicyBreachPlanViews(List<PolicyBreachPlan> items) {
        List<PolicyBreachPlanView> views = new ArrayList<>();
        for (PolicyBreachPlan item : items) {
            views.add(toPolicyBreachPlanView(item));
        }
        return views;
    }

    public static double sumPolicyBreachPlanView(PolicyBreachPlanView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedBudget + (double) parsedStartsAt + parsedFxRate;
    }
}
