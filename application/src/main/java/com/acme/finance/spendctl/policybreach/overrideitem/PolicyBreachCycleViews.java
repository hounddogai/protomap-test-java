package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachCycleViews {
    private PolicyBreachCycleViews() {}

    public static PolicyBreachCycleView toPolicyBreachCycleView(PolicyBreachCycle item) {
        return new PolicyBreachCycleView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.isVisible()),
                item.getContactEmail(),
                Text.truncate(item.getNotes(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachCycleView> toPolicyBreachCycleViews(List<PolicyBreachCycle> items) {
        List<PolicyBreachCycleView> views = new ArrayList<>();
        for (PolicyBreachCycle item : items) {
            views.add(toPolicyBreachCycleView(item));
        }
        return views;
    }

    public static double sumPolicyBreachCycleView(PolicyBreachCycleView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedSequence + (double) parsedPriority;
    }
}
