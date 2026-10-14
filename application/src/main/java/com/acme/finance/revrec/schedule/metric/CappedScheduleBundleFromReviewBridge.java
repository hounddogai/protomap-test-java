package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.revrec.standaloneprice.adjustment.ManualStandalonePriceRulePolicies;
import com.acme.finance.revrec.standaloneprice.adjustment.RollingStandalonePriceReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedScheduleBundleFromReviewBridge {
    private CappedScheduleBundleFromReviewBridge() {}

    public static Map<String, Double> summarizeRollingStandalonePriceReviewsForBundle(List<RollingStandalonePriceReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingStandalonePriceReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CappedScheduleBundle> deriveCappedScheduleBundlesFromReview(List<RollingStandalonePriceReview> items) {
        List<CappedScheduleBundle> out = new ArrayList<>();
        for (RollingStandalonePriceReview item : items) {
            CappedScheduleBundle derived = CappedScheduleBundles.newCappedScheduleBundle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimateCappedScheduleBundle(CappedScheduleBundle item) {
        return ManualStandalonePriceRulePolicies.manualStandalonePriceRuleWeight(6, true);
    }
}
