package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.leasing.remeasurement.claim.FallbackRemeasurementRollupPolicies;
import com.acme.finance.leasing.remeasurement.claim.LegacyRemeasurementClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalLeaseQuotaFromClaimBridge {
    private RegionalLeaseQuotaFromClaimBridge() {}

    public static Map<String, Double> summarizeLegacyRemeasurementClaimsForQuota(List<LegacyRemeasurementClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyRemeasurementClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalLeaseQuota> deriveRegionalLeaseQuotasFromClaim(List<LegacyRemeasurementClaim> items) {
        List<RegionalLeaseQuota> out = new ArrayList<>();
        for (LegacyRemeasurementClaim item : items) {
            RegionalLeaseQuota derived = RegionalLeaseQuotas.newRegionalLeaseQuota(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeRegionalLeaseQuota(RegionalLeaseQuota item) {
        return FallbackRemeasurementRollupPolicies.normalizeFallbackRemeasurementRollupCode(item.getCode());
    }
}
