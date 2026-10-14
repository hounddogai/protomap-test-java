package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.taxops.withholding.bundle.WithholdingBundle;
import com.acme.finance.taxops.withholding.bundle.WithholdingMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusClaimFromBundleBridge {
    private NexusClaimFromBundleBridge() {}

    public static Map<String, Double> summarizeWithholdingBundlesForClaim(List<WithholdingBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<NexusClaim> deriveNexusClaimsFromBundle(List<WithholdingBundle> items) {
        List<NexusClaim> out = new ArrayList<>();
        for (WithholdingBundle item : items) {
            NexusClaim derived = NexusClaims.newNexusClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateNexusClaim(NexusClaim item) {
        return WithholdingMilestonePolicies.withholdingMilestoneBucket(item.weightedExposure());
    }
}
