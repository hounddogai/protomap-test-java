package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.taxops.taxreturn.review.StrictTaxReturnReviewPolicies;
import com.acme.finance.taxops.taxreturn.review.TaxReturnBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalNexusAdjustmentFromBundleBridge {
    private GlobalNexusAdjustmentFromBundleBridge() {}

    public static Map<String, Double> summarizeTaxReturnBundlesForAdjustment(List<TaxReturnBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalNexusAdjustment> deriveGlobalNexusAdjustmentsFromBundle(List<TaxReturnBundle> items) {
        List<GlobalNexusAdjustment> out = new ArrayList<>();
        for (TaxReturnBundle item : items) {
            GlobalNexusAdjustment derived = GlobalNexusAdjustments.newGlobalNexusAdjustment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyGlobalNexusAdjustmentExtra(GlobalNexusAdjustment item) {
        return StrictTaxReturnReviewPolicies.strictTaxReturnReviewBucket(item.adjustedValue());
    }
}
