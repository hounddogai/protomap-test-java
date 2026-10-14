package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.leasing.remeasurement.agreement.RemeasurementAgreementPolicies;
import com.acme.finance.leasing.remeasurement.agreement.RemeasurementProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingRightOfUseAllocationFromProfileBridge {
    private PendingRightOfUseAllocationFromProfileBridge() {}

    public static Map<String, Double> summarizeRemeasurementProfilesForAllocation(List<RemeasurementProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingRightOfUseAllocation> derivePendingRightOfUseAllocationsFromProfile(List<RemeasurementProfile> items) {
        List<PendingRightOfUseAllocation> out = new ArrayList<>();
        for (RemeasurementProfile item : items) {
            PendingRightOfUseAllocation derived = PendingRightOfUseAllocations.newPendingRightOfUseAllocation(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankPendingRightOfUseAllocation(PendingRightOfUseAllocation item) {
        return RemeasurementAgreementPolicies.remeasurementAgreementBucket(item.adjustedExposure());
    }
}
