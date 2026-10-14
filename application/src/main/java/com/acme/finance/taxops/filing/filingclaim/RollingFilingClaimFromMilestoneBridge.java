package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.taxops.withholding.milestone.PrimaryWithholdingMilestone;
import com.acme.finance.taxops.withholding.milestone.PrimaryWithholdingMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingFilingClaimFromMilestoneBridge {
    private RollingFilingClaimFromMilestoneBridge() {}

    public static Map<String, Double> summarizePrimaryWithholdingMilestonesForClaim(List<PrimaryWithholdingMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryWithholdingMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingFilingClaim> deriveRollingFilingClaimsFromMilestone(List<PrimaryWithholdingMilestone> items) {
        List<RollingFilingClaim> out = new ArrayList<>();
        for (PrimaryWithholdingMilestone item : items) {
            RollingFilingClaim derived = RollingFilingClaims.newRollingFilingClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileRollingFilingClaim(RollingFilingClaim item) {
        return PrimaryWithholdingMilestonePolicies.primaryWithholdingMilestoneWeight(4, true);
    }
}
