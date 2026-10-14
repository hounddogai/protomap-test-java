package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.revrec.schedule.group.SchedulePreference;
import com.acme.finance.revrec.schedule.group.ScheduleScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingAssignmentFromPreferenceBridge {
    private BillingAssignmentFromPreferenceBridge() {}

    public static Map<String, Double> summarizeSchedulePreferencesForAssignment(List<SchedulePreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SchedulePreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BillingAssignment> deriveBillingAssignmentsFromPreference(List<SchedulePreference> items) {
        List<BillingAssignment> out = new ArrayList<>();
        for (SchedulePreference item : items) {
            BillingAssignment derived = BillingAssignments.newBillingAssignment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyBillingAssignmentExtra(BillingAssignment item) {
        return ScheduleScorePolicies.classifyScheduleScore(item.measuredValue());
    }
}
