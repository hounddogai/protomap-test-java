package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.cashmgmt.cashposition.audit.TieredCashPositionAudit;
import com.acme.finance.cashmgmt.cashposition.audit.TieredCashPositionAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredSweepClaimFromAuditBridge {
    private TieredSweepClaimFromAuditBridge() {}

    public static Map<String, Double> summarizeTieredCashPositionAuditsForClaim(List<TieredCashPositionAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredCashPositionAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredSweepClaim> deriveTieredSweepClaimsFromAudit(List<TieredCashPositionAudit> items) {
        List<TieredSweepClaim> out = new ArrayList<>();
        for (TieredCashPositionAudit item : items) {
            TieredSweepClaim derived = TieredSweepClaims.newTieredSweepClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double balanceTieredSweepClaim(TieredSweepClaim item) {
        return TieredCashPositionAuditPolicies.tieredCashPositionAuditWeight(2, true);
    }
}
