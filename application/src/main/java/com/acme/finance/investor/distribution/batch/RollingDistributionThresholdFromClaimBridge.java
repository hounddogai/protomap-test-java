package com.acme.finance.investor.distribution.batch;

import com.acme.finance.investor.fund.variance.RegionalFundClaim;
import com.acme.finance.investor.fund.variance.RollingFundSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingDistributionThresholdFromClaimBridge {
    private RollingDistributionThresholdFromClaimBridge() {}

    public static Map<String, Double> summarizeRegionalFundClaimsForThreshold(List<RegionalFundClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalFundClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingDistributionThreshold> deriveRollingDistributionThresholdsFromClaim(List<RegionalFundClaim> items) {
        List<RollingDistributionThreshold> out = new ArrayList<>();
        for (RegionalFundClaim item : items) {
            RollingDistributionThreshold derived = RollingDistributionThresholds.newRollingDistributionThreshold(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceRollingDistributionThreshold(RollingDistributionThreshold item) {
        return RollingFundSnapshotPolicies.rollingFundSnapshotBucket(item.netValue());
    }
}
