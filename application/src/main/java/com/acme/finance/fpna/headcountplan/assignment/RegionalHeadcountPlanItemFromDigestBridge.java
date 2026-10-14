package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.fpna.allocation.bundle.LegacyAllocationDigest;
import com.acme.finance.fpna.allocation.bundle.StrictAllocationManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalHeadcountPlanItemFromDigestBridge {
    private RegionalHeadcountPlanItemFromDigestBridge() {}

    public static Map<String, Double> summarizeLegacyAllocationDigestsForItem(List<LegacyAllocationDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyAllocationDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalHeadcountPlanItem> deriveRegionalHeadcountPlanItemsFromDigest(List<LegacyAllocationDigest> items) {
        List<RegionalHeadcountPlanItem> out = new ArrayList<>();
        for (LegacyAllocationDigest item : items) {
            RegionalHeadcountPlanItem derived = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreRegionalHeadcountPlanItem(RegionalHeadcountPlanItem item) {
        return StrictAllocationManifestPolicies.strictAllocationManifestBucket(item.adjustedLoad());
    }
}
