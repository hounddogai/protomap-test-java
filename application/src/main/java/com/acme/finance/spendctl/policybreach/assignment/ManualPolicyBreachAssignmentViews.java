package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPolicyBreachAssignmentViews {
    private ManualPolicyBreachAssignmentViews() {}

    public static ManualPolicyBreachAssignmentView toManualPolicyBreachAssignmentView(ManualPolicyBreachAssignment item) {
        return new ManualPolicyBreachAssignmentView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getSource(),
                Text.truncate(item.getGlAccount(), 80),
                Text.truncate(item.getOwnerId(), 40),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPolicyBreachAssignmentView> toManualPolicyBreachAssignmentViews(List<ManualPolicyBreachAssignment> items) {
        List<ManualPolicyBreachAssignmentView> views = new ArrayList<>();
        for (ManualPolicyBreachAssignment item : items) {
            views.add(toManualPolicyBreachAssignmentView(item));
        }
        return views;
    }

    public static double sumManualPolicyBreachAssignmentView(ManualPolicyBreachAssignmentView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedRatio + parsedThreshold;
    }
}
