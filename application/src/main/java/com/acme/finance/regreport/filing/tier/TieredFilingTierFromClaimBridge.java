package com.acme.finance.regreport.filing.tier;

import com.acme.finance.regreport.attestation.claim.DefaultAttestationScorePolicies;
import com.acme.finance.regreport.attestation.claim.LegacyAttestationClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredFilingTierFromClaimBridge {
    private TieredFilingTierFromClaimBridge() {}

    public static Map<String, Double> summarizeLegacyAttestationClaimsForTier(List<LegacyAttestationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyAttestationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TieredFilingTier> deriveTieredFilingTiersFromClaim(List<LegacyAttestationClaim> items) {
        List<TieredFilingTier> out = new ArrayList<>();
        for (LegacyAttestationClaim item : items) {
            TieredFilingTier derived = TieredFilingTiers.newTieredFilingTier(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchTieredFilingTier(TieredFilingTier item) {
        return DefaultAttestationScorePolicies.defaultAttestationScoreWeight(1, true);
    }
}
