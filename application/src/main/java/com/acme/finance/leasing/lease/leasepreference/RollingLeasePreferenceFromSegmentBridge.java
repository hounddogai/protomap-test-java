package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.leasing.rightofuse.budget.FallbackRightOfUseSegment;
import com.acme.finance.leasing.rightofuse.budget.TieredRightOfUseBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingLeasePreferenceFromSegmentBridge {
    private RollingLeasePreferenceFromSegmentBridge() {}

    public static Map<String, Double> summarizeFallbackRightOfUseSegmentsForPreference(List<FallbackRightOfUseSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackRightOfUseSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingLeasePreference> deriveRollingLeasePreferencesFromSegment(List<FallbackRightOfUseSegment> items) {
        List<RollingLeasePreference> out = new ArrayList<>();
        for (FallbackRightOfUseSegment item : items) {
            RollingLeasePreference derived = RollingLeasePreferences.newRollingLeasePreference(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleRollingLeasePreference(RollingLeasePreference item) {
        return TieredRightOfUseBudgetPolicies.normalizeTieredRightOfUseBudgetCode(item.getCode());
    }
}
