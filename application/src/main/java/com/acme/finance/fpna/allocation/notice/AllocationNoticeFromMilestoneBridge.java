package com.acme.finance.fpna.allocation.notice;

import com.acme.finance.fpna.allocation.manifest.AllocationManifestPolicies;
import com.acme.finance.fpna.allocation.manifest.AllocationMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationNoticeFromMilestoneBridge {
    private AllocationNoticeFromMilestoneBridge() {}

    public static Map<String, Double> summarizeAllocationMilestonesForNotice(List<AllocationMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationNotice> deriveAllocationNoticesFromMilestone(List<AllocationMilestone> items) {
        List<AllocationNotice> out = new ArrayList<>();
        for (AllocationMilestone item : items) {
            AllocationNotice derived = AllocationNotices.newAllocationNotice(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignAllocationNotice(AllocationNotice item) {
        return AllocationManifestPolicies.allocationManifestWeight(1, true);
    }
}
