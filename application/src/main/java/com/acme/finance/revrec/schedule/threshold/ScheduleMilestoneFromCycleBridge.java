package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.revrec.contract.cycle.ContractAssignmentPolicies;
import com.acme.finance.revrec.contract.cycle.ContractCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleMilestoneFromCycleBridge {
    private ScheduleMilestoneFromCycleBridge() {}

    public static Map<String, Double> summarizeContractCyclesForMilestone(List<ContractCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleMilestone> deriveScheduleMilestonesFromCycle(List<ContractCycle> items) {
        List<ScheduleMilestone> out = new ArrayList<>();
        for (ContractCycle item : items) {
            ScheduleMilestone derived = ScheduleMilestones.newScheduleMilestone(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeScheduleMilestone(ScheduleMilestone item) {
        return ContractAssignmentPolicies.contractAssignmentWeight(1, true);
    }
}
