package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.credit.exposure.exposurebundle.ExposureProfile;
import com.acme.finance.credit.exposure.exposurebundle.FallbackExposureMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachClaimFromProfileBridge {
    private LimitBreachClaimFromProfileBridge() {}

    public static Map<String, Double> summarizeExposureProfilesForClaim(List<ExposureProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachClaim> deriveLimitBreachClaimsFromProfile(List<ExposureProfile> items) {
        List<LimitBreachClaim> out = new ArrayList<>();
        for (ExposureProfile item : items) {
            LimitBreachClaim derived = LimitBreachClaims.newLimitBreachClaim(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeLimitBreachClaim(LimitBreachClaim item) {
        return FallbackExposureMappingPolicies.normalizeFallbackExposureMappingCode(item.getCode());
    }
}
