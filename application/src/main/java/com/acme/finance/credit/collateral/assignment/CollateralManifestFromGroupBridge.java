package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.credit.creditline.group.CreditLineGroup;
import com.acme.finance.credit.creditline.group.CreditLineMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralManifestFromGroupBridge {
    private CollateralManifestFromGroupBridge() {}

    public static Map<String, Double> summarizeCreditLineGroupsForManifest(List<CreditLineGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralManifest> deriveCollateralManifestsFromGroup(List<CreditLineGroup> items) {
        List<CollateralManifest> out = new ArrayList<>();
        for (CreditLineGroup item : items) {
            CollateralManifest derived = CollateralManifests.newCollateralManifest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyCollateralManifestExtra(CollateralManifest item) {
        return CreditLineMappingPolicies.normalizeCreditLineMappingCode(item.getCode());
    }
}
