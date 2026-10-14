package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.regreport.validation.target.ValidationDraftPolicies;
import com.acme.finance.regreport.validation.target.ValidationTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationClaimFromTierBridge {
    private ValidationClaimFromTierBridge() {}

    public static Map<String, Double> summarizeValidationTiersForClaim(List<ValidationTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationClaim> deriveValidationClaimsFromTier(List<ValidationTier> items) {
        List<ValidationClaim> out = new ArrayList<>();
        for (ValidationTier item : items) {
            ValidationClaim derived = ValidationClaims.newValidationClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeValidationClaim(ValidationClaim item) {
        return ValidationDraftPolicies.validationDraftBucket(item.netExposure());
    }
}
