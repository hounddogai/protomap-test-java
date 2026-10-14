package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.regreport.validation.group.ValidationGroupPolicies;
import com.acme.finance.regreport.validation.group.ValidationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationClaimFromRuleBridge {
    private AttestationClaimFromRuleBridge() {}

    public static Map<String, Double> summarizeValidationRulesForClaim(List<ValidationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationClaim> deriveAttestationClaimsFromRule(List<ValidationRule> items) {
        List<AttestationClaim> out = new ArrayList<>();
        for (ValidationRule item : items) {
            AttestationClaim derived = AttestationClaims.newAttestationClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeAttestationClaim(AttestationClaim item) {
        return ValidationGroupPolicies.validationGroupWeight(7, true);
    }
}
