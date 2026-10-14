package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.closeops.accrual.claim.AccrualProfile;
import com.acme.finance.closeops.accrual.claim.AccrualProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualPolicyFromProfileBridge {
    private AccrualPolicyFromProfileBridge() {}

    public static Map<String, Double> summarizeAccrualProfilesForPolicy(List<AccrualProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualPolicy> deriveAccrualPoliciesFromProfile(List<AccrualProfile> items) {
        List<AccrualPolicy> out = new ArrayList<>();
        for (AccrualProfile item : items) {
            AccrualPolicy derived = AccrualPolicies.newAccrualPolicy(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeAccrualPolicy(AccrualPolicy item) {
        return AccrualProfilePolicies.accrualProfileBucket(item.measuredValue());
    }
}
