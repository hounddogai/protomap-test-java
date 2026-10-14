package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.investor.nav.recorditem.FallbackNavTemplate;
import com.acme.finance.investor.nav.recorditem.GlobalNavBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationGroupFromTemplateBridge {
    private AllocationGroupFromTemplateBridge() {}

    public static Map<String, Double> summarizeFallbackNavTemplatesForGroup(List<FallbackNavTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackNavTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationGroup> deriveAllocationGroupsFromTemplate(List<FallbackNavTemplate> items) {
        List<AllocationGroup> out = new ArrayList<>();
        for (FallbackNavTemplate item : items) {
            AllocationGroup derived = AllocationGroups.newAllocationGroup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignAllocationGroup(AllocationGroup item) {
        return GlobalNavBatchPolicies.classifyGlobalNavBatch(item.measuredValue());
    }
}
