package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.leasing.lease.rollup.LeaseTarget;
import com.acme.finance.leasing.lease.rollup.LeaseTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalProfileFromTargetBridge {
    private RenewalProfileFromTargetBridge() {}

    public static Map<String, Double> summarizeLeaseTargetsForProfile(List<LeaseTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalProfile> deriveRenewalProfilesFromTarget(List<LeaseTarget> items) {
        List<RenewalProfile> out = new ArrayList<>();
        for (LeaseTarget item : items) {
            RenewalProfile derived = RenewalProfiles.newRenewalProfile(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeRenewalProfile(RenewalProfile item) {
        return LeaseTargetPolicies.classifyLeaseTarget(item.netExposure());
    }
}
