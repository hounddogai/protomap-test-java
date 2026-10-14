package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.fpna.scenario.recorditem.CappedScenarioNotice;
import com.acme.finance.fpna.scenario.recorditem.ScenarioPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationGroupFromNoticeBridge {
    private AllocationGroupFromNoticeBridge() {}

    public static Map<String, Double> summarizeCappedScenarioNoticesForGroup(List<CappedScenarioNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedScenarioNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationGroup> deriveAllocationGroupsFromNotice(List<CappedScenarioNotice> items) {
        List<AllocationGroup> out = new ArrayList<>();
        for (CappedScenarioNotice item : items) {
            AllocationGroup derived = AllocationGroups.newAllocationGroup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceAllocationGroup(AllocationGroup item) {
        return ScenarioPlanPolicies.normalizeScenarioPlanCode(item.getCode());
    }
}
