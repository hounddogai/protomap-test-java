package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.regreport.submission.tier.PendingSubmissionTier;
import com.acme.finance.regreport.submission.tier.PendingSubmissionTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultAttestationRuleFromTierBridge {
    private DefaultAttestationRuleFromTierBridge() {}

    public static Map<String, Double> summarizePendingSubmissionTiersForRule(List<PendingSubmissionTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingSubmissionTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultAttestationRule> deriveDefaultAttestationRulesFromTier(List<PendingSubmissionTier> items) {
        List<DefaultAttestationRule> out = new ArrayList<>();
        for (PendingSubmissionTier item : items) {
            DefaultAttestationRule derived = DefaultAttestationRules.newDefaultAttestationRule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitDefaultAttestationRule(DefaultAttestationRule item) {
        return PendingSubmissionTierPolicies.normalizePendingSubmissionTierCode(item.getCode());
    }
}
