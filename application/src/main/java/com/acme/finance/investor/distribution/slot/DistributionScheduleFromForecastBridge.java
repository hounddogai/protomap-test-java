package com.acme.finance.investor.distribution.slot;

import com.acme.finance.investor.commitment.proposal.DefaultCommitmentForecast;
import com.acme.finance.investor.commitment.proposal.LenientCommitmentBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionScheduleFromForecastBridge {
    private DistributionScheduleFromForecastBridge() {}

    public static Map<String, Double> summarizeDefaultCommitmentForecastsForSchedule(List<DefaultCommitmentForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultCommitmentForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionSchedule> deriveDistributionSchedulesFromForecast(List<DefaultCommitmentForecast> items) {
        List<DistributionSchedule> out = new ArrayList<>();
        for (DefaultCommitmentForecast item : items) {
            DistributionSchedule derived = DistributionSchedules.newDistributionSchedule(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchDistributionSchedule(DistributionSchedule item) {
        return LenientCommitmentBundlePolicies.classifyLenientCommitmentBundle(item.projectedExposure());
    }
}
