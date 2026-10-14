package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.taxops.filing.filingclaim.RollingFilingClaim;
import com.acme.finance.taxops.filing.filingclaim.RollingFilingClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingNexusMappingFromClaimBridge {
    private RollingNexusMappingFromClaimBridge() {}

    public static Map<String, Double> summarizeRollingFilingClaimsForMapping(List<RollingFilingClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingFilingClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingNexusMapping> deriveRollingNexusMappingsFromClaim(List<RollingFilingClaim> items) {
        List<RollingNexusMapping> out = new ArrayList<>();
        for (RollingFilingClaim item : items) {
            RollingNexusMapping derived = RollingNexusMappings.newRollingNexusMapping(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileRollingNexusMapping(RollingNexusMapping item) {
        return RollingFilingClaimPolicies.rollingFilingClaimWeight(4, true);
    }
}
