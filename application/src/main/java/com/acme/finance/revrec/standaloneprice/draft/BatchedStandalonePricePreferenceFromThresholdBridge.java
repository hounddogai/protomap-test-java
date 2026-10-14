package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.revrec.billing.budget.ScheduledBillingThreshold;
import com.acme.finance.revrec.billing.budget.ScheduledBillingThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedStandalonePricePreferenceFromThresholdBridge {
    private BatchedStandalonePricePreferenceFromThresholdBridge() {}

    public static Map<String, Double> summarizeScheduledBillingThresholdsForPreference(List<ScheduledBillingThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledBillingThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedStandalonePricePreference> deriveBatchedStandalonePricePreferencesFromThreshold(List<ScheduledBillingThreshold> items) {
        List<BatchedStandalonePricePreference> out = new ArrayList<>();
        for (ScheduledBillingThreshold item : items) {
            BatchedStandalonePricePreference derived = BatchedStandalonePricePreferences.newBatchedStandalonePricePreference(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleBatchedStandalonePricePreference(BatchedStandalonePricePreference item) {
        return ScheduledBillingThresholdPolicies.classifyScheduledBillingThreshold(item.effectiveValue());
    }
}
