package com.acme.finance.credit.exposure.segment;

import com.acme.finance.credit.limitbreach.breachgroup.LimitBreachOverridePolicies;
import com.acme.finance.credit.limitbreach.breachgroup.TieredLimitBreachGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedExposureBundleFromGroupBridge {
    private BatchedExposureBundleFromGroupBridge() {}

    public static Map<String, Double> summarizeTieredLimitBreachGroupsForBundle(List<TieredLimitBreachGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredLimitBreachGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedExposureBundle> deriveBatchedExposureBundlesFromGroup(List<TieredLimitBreachGroup> items) {
        List<BatchedExposureBundle> out = new ArrayList<>();
        for (TieredLimitBreachGroup item : items) {
            BatchedExposureBundle derived = BatchedExposureBundles.newBatchedExposureBundle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchBatchedExposureBundle(BatchedExposureBundle item) {
        return LimitBreachOverridePolicies.normalizeLimitBreachOverrideCode(item.getCode());
    }
}
