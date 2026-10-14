package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.credit.collateral.claim.CollateralClaim;
import com.acme.finance.credit.collateral.claim.StrictCollateralTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledLimitBreachEntryFromClaimBridge {
    private ScheduledLimitBreachEntryFromClaimBridge() {}

    public static Map<String, Double> summarizeCollateralClaimsForEntry(List<CollateralClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledLimitBreachEntry> deriveScheduledLimitBreachEntriesFromClaim(List<CollateralClaim> items) {
        List<ScheduledLimitBreachEntry> out = new ArrayList<>();
        for (CollateralClaim item : items) {
            ScheduledLimitBreachEntry derived = ScheduledLimitBreachEntries.newScheduledLimitBreachEntry(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitScheduledLimitBreachEntry(ScheduledLimitBreachEntry item) {
        return StrictCollateralTargetPolicies.normalizeStrictCollateralTargetCode(item.getCode());
    }
}
