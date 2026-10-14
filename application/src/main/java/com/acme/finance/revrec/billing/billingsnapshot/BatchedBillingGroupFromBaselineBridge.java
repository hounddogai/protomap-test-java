package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.revrec.standaloneprice.pricewindow.StandalonePriceBaseline;
import com.acme.finance.revrec.standaloneprice.pricewindow.StandalonePriceBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedBillingGroupFromBaselineBridge {
    private BatchedBillingGroupFromBaselineBridge() {}

    public static Map<String, Double> summarizeStandalonePriceBaselinesForGroup(List<StandalonePriceBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedBillingGroup> deriveBatchedBillingGroupsFromBaseline(List<StandalonePriceBaseline> items) {
        List<BatchedBillingGroup> out = new ArrayList<>();
        for (StandalonePriceBaseline item : items) {
            BatchedBillingGroup derived = BatchedBillingGroups.newBatchedBillingGroup(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double applyBatchedBillingGroup(BatchedBillingGroup item) {
        return StandalonePriceBaselinePolicies.standalonePriceBaselineWeight(3, true);
    }
}
