package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.leasing.lease.manifest.ManualLeaseManifest;
import com.acme.finance.leasing.lease.manifest.ManualLeaseManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryRightOfUseOverrideFromManifestBridge {
    private PrimaryRightOfUseOverrideFromManifestBridge() {}

    public static Map<String, Double> summarizeManualLeaseManifestsForOverride(List<ManualLeaseManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualLeaseManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryRightOfUseOverride> derivePrimaryRightOfUseOverridesFromManifest(List<ManualLeaseManifest> items) {
        List<PrimaryRightOfUseOverride> out = new ArrayList<>();
        for (ManualLeaseManifest item : items) {
            PrimaryRightOfUseOverride derived = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String derivePrimaryRightOfUseOverride(PrimaryRightOfUseOverride item) {
        return ManualLeaseManifestPolicies.manualLeaseManifestBucket(item.effectiveLoad());
    }
}
