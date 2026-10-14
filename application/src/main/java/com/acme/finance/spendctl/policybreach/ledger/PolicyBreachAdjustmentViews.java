package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachAdjustmentViews {
    private PolicyBreachAdjustmentViews() {}

    public static PolicyBreachAdjustmentView toPolicyBreachAdjustmentView(PolicyBreachAdjustment item) {
        return new PolicyBreachAdjustmentView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachAdjustmentView> toPolicyBreachAdjustmentViews(List<PolicyBreachAdjustment> items) {
        List<PolicyBreachAdjustmentView> views = new ArrayList<>();
        for (PolicyBreachAdjustment item : items) {
            views.add(toPolicyBreachAdjustmentView(item));
        }
        return views;
    }

    public static double sumPolicyBreachAdjustmentView(PolicyBreachAdjustmentView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedScore = Double.parseDouble(view.score());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedUpdatedAt + parsedScore + (double) parsedTenorDays;
    }
}
