package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.taxops.withholding.claim.WithholdingClaim;
import com.acme.finance.taxops.withholding.claim.WithholdingClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionMappingFromClaimBridge {
    private ProvisionMappingFromClaimBridge() {}

    public static Map<String, Double> summarizeWithholdingClaimsForMapping(List<WithholdingClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionMapping> deriveProvisionMappingsFromClaim(List<WithholdingClaim> items) {
        List<ProvisionMapping> out = new ArrayList<>();
        for (WithholdingClaim item : items) {
            ProvisionMapping derived = ProvisionMappings.newProvisionMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeProvisionMapping(ProvisionMapping item) {
        return WithholdingClaimPolicies.classifyWithholdingClaim(item.netValue());
    }
}
