package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.taxops.provision.window.FallbackProvisionForecast;
import com.acme.finance.taxops.provision.window.ProvisionPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackWithholdingClaimFromForecastBridge {
    private FallbackWithholdingClaimFromForecastBridge() {}

    public static Map<String, Double> summarizeFallbackProvisionForecastsForClaim(List<FallbackProvisionForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackProvisionForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackWithholdingClaim> deriveFallbackWithholdingClaimsFromForecast(List<FallbackProvisionForecast> items) {
        List<FallbackWithholdingClaim> out = new ArrayList<>();
        for (FallbackProvisionForecast item : items) {
            FallbackWithholdingClaim derived = FallbackWithholdingClaims.newFallbackWithholdingClaim(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitFallbackWithholdingClaim(FallbackWithholdingClaim item) {
        return ProvisionPolicyPolicies.classifyProvisionPolicy(item.adjustedVolume());
    }
}
