package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.revrec.deferral.allocation.DeferralClaim;
import com.acme.finance.revrec.deferral.allocation.DeferralClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePricePreferenceFromClaimBridge {
    private StandalonePricePreferenceFromClaimBridge() {}

    public static Map<String, Double> summarizeDeferralClaimsForPreference(List<DeferralClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePricePreference> deriveStandalonePricePreferencesFromClaim(List<DeferralClaim> items) {
        List<StandalonePricePreference> out = new ArrayList<>();
        for (DeferralClaim item : items) {
            StandalonePricePreference derived = StandalonePricePreferences.newStandalonePricePreference(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchStandalonePricePreference(StandalonePricePreference item) {
        return DeferralClaimPolicies.deferralClaimWeight(7, true);
    }
}
