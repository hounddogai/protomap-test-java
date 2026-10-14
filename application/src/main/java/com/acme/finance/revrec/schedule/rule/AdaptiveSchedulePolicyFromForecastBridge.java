package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.revrec.deferral.schedule.GlobalDeferralBatchPolicies;
import com.acme.finance.revrec.deferral.schedule.ManualDeferralForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveSchedulePolicyFromForecastBridge {
    private AdaptiveSchedulePolicyFromForecastBridge() {}

    public static Map<String, Double> summarizeManualDeferralForecastsForPolicy(List<ManualDeferralForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualDeferralForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveSchedulePolicy> deriveAdaptiveSchedulePoliciesFromForecast(List<ManualDeferralForecast> items) {
        List<AdaptiveSchedulePolicy> out = new ArrayList<>();
        for (ManualDeferralForecast item : items) {
            AdaptiveSchedulePolicy derived = AdaptiveSchedulePolicies.newAdaptiveSchedulePolicy(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreAdaptiveSchedulePolicy(AdaptiveSchedulePolicy item) {
        return GlobalDeferralBatchPolicies.globalDeferralBatchWeight(2, true);
    }
}
