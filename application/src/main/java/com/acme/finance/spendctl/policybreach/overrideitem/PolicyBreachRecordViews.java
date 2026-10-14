package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachRecordViews {
    private PolicyBreachRecordViews() {}

    public static PolicyBreachRecordView toPolicyBreachRecordView(PolicyBreachRecord item) {
        return new PolicyBreachRecordView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isActive()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachRecordView> toPolicyBreachRecordViews(List<PolicyBreachRecord> items) {
        List<PolicyBreachRecordView> views = new ArrayList<>();
        for (PolicyBreachRecord item : items) {
            views.add(toPolicyBreachRecordView(item));
        }
        return views;
    }

    public static double sumPolicyBreachRecordView(PolicyBreachRecordView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCeiling;
    }
}
