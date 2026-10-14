package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.fpna.driver.driveragreement.CappedDriverAgreementPolicies;
import com.acme.finance.fpna.driver.driveragreement.LenientDriverDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPlanVersionAllocationFromDigestBridge {
    private FallbackPlanVersionAllocationFromDigestBridge() {}

    public static Map<String, Double> summarizeLenientDriverDigestsForAllocation(List<LenientDriverDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientDriverDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPlanVersionAllocation> deriveFallbackPlanVersionAllocationsFromDigest(List<LenientDriverDigest> items) {
        List<FallbackPlanVersionAllocation> out = new ArrayList<>();
        for (LenientDriverDigest item : items) {
            FallbackPlanVersionAllocation derived = FallbackPlanVersionAllocations.newFallbackPlanVersionAllocation(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyFallbackPlanVersionAllocation(FallbackPlanVersionAllocation item) {
        return CappedDriverAgreementPolicies.cappedDriverAgreementWeight(9, true);
    }
}
