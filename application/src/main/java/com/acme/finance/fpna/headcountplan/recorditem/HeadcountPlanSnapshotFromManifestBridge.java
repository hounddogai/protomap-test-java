package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.fpna.variance.manifest.ManualVarianceManifest;
import com.acme.finance.fpna.variance.manifest.VarianceSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanSnapshotFromManifestBridge {
    private HeadcountPlanSnapshotFromManifestBridge() {}

    public static Map<String, Double> summarizeManualVarianceManifestsForSnapshot(List<ManualVarianceManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualVarianceManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanSnapshot> deriveHeadcountPlanSnapshotsFromManifest(List<ManualVarianceManifest> items) {
        List<HeadcountPlanSnapshot> out = new ArrayList<>();
        for (ManualVarianceManifest item : items) {
            HeadcountPlanSnapshot derived = HeadcountPlanSnapshots.newHeadcountPlanSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planHeadcountPlanSnapshot(HeadcountPlanSnapshot item) {
        return VarianceSlotPolicies.varianceSlotBucket(item.projectedExposure());
    }
}
