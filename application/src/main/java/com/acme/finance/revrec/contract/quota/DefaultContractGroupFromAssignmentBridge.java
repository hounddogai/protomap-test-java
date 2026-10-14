package com.acme.finance.revrec.contract.quota;

import com.acme.finance.revrec.schedule.claim.RegionalScheduleItemPolicies;
import com.acme.finance.revrec.schedule.claim.ScheduledScheduleAssignment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultContractGroupFromAssignmentBridge {
    private DefaultContractGroupFromAssignmentBridge() {}

    public static Map<String, Double> summarizeScheduledScheduleAssignmentsForGroup(List<ScheduledScheduleAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledScheduleAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultContractGroup> deriveDefaultContractGroupsFromAssignment(List<ScheduledScheduleAssignment> items) {
        List<DefaultContractGroup> out = new ArrayList<>();
        for (ScheduledScheduleAssignment item : items) {
            DefaultContractGroup derived = DefaultContractGroups.newDefaultContractGroup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectDefaultContractGroup(DefaultContractGroup item) {
        return RegionalScheduleItemPolicies.regionalScheduleItemBucket(item.effectiveValue());
    }
}
