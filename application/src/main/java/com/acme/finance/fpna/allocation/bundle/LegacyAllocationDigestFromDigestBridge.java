package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.fpna.planversion.proposal.ManualPlanVersionForecastPolicies;
import com.acme.finance.fpna.planversion.proposal.PrimaryPlanVersionDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAllocationDigestFromDigestBridge {
    private LegacyAllocationDigestFromDigestBridge() {}

    public static Map<String, Double> summarizePrimaryPlanVersionDigestsForDigest(List<PrimaryPlanVersionDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryPlanVersionDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAllocationDigest> deriveLegacyAllocationDigestsFromDigest(List<PrimaryPlanVersionDigest> items) {
        List<LegacyAllocationDigest> out = new ArrayList<>();
        for (PrimaryPlanVersionDigest item : items) {
            LegacyAllocationDigest derived = LegacyAllocationDigests.newLegacyAllocationDigest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchLegacyAllocationDigest(LegacyAllocationDigest item) {
        return ManualPlanVersionForecastPolicies.normalizeManualPlanVersionForecastCode(item.getCode());
    }
}
