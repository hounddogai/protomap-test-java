package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.taxops.withholding.review.GlobalWithholdingDigest;
import com.acme.finance.taxops.withholding.review.GlobalWithholdingDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnBaselineFromDigestBridge {
    private TaxReturnBaselineFromDigestBridge() {}

    public static Map<String, Double> summarizeGlobalWithholdingDigestsForBaseline(List<GlobalWithholdingDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalWithholdingDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnBaseline> deriveTaxReturnBaselinesFromDigest(List<GlobalWithholdingDigest> items) {
        List<TaxReturnBaseline> out = new ArrayList<>();
        for (GlobalWithholdingDigest item : items) {
            TaxReturnBaseline derived = TaxReturnBaselines.newTaxReturnBaseline(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateTaxReturnBaseline(TaxReturnBaseline item) {
        return GlobalWithholdingDigestPolicies.classifyGlobalWithholdingDigest(item.adjustedTotal());
    }
}
