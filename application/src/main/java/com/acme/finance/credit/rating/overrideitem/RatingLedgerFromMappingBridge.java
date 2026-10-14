package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.credit.creditline.lineassignment.AdaptiveCreditLineMapping;
import com.acme.finance.credit.creditline.lineassignment.AdaptiveCreditLineMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingLedgerFromMappingBridge {
    private RatingLedgerFromMappingBridge() {}

    public static Map<String, Double> summarizeAdaptiveCreditLineMappingsForLedger(List<AdaptiveCreditLineMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveCreditLineMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RatingLedger> deriveRatingLedgersFromMapping(List<AdaptiveCreditLineMapping> items) {
        List<RatingLedger> out = new ArrayList<>();
        for (AdaptiveCreditLineMapping item : items) {
            RatingLedger derived = RatingLedgers.newRatingLedger(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveRatingLedger(RatingLedger item) {
        return AdaptiveCreditLineMappingPolicies.adaptiveCreditLineMappingBucket(item.effectiveLoad());
    }
}
