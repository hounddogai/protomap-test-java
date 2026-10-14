package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.fpna.headcountplan.recorditem.HeadcountPlanSlotPolicies;
import com.acme.finance.fpna.headcountplan.recorditem.HeadcountPlanSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationProfileFromSnapshotBridge {
    private AllocationProfileFromSnapshotBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanSnapshotsForProfile(List<HeadcountPlanSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationProfile> deriveAllocationProfilesFromSnapshot(List<HeadcountPlanSnapshot> items) {
        List<AllocationProfile> out = new ArrayList<>();
        for (HeadcountPlanSnapshot item : items) {
            AllocationProfile derived = AllocationProfiles.newAllocationProfile(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchAllocationProfile(AllocationProfile item) {
        return HeadcountPlanSlotPolicies.classifyHeadcountPlanSlot(item.netExposure());
    }
}
