package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.leasing.lease.leasethreshold.StrictLeaseBaseline;
import com.acme.finance.leasing.lease.leasethreshold.StrictLeaseBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementScoreFromBaselineBridge {
    private RemeasurementScoreFromBaselineBridge() {}

    public static Map<String, Double> summarizeStrictLeaseBaselinesForScore(List<StrictLeaseBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictLeaseBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementScore> deriveRemeasurementScoresFromBaseline(List<StrictLeaseBaseline> items) {
        List<RemeasurementScore> out = new ArrayList<>();
        for (StrictLeaseBaseline item : items) {
            RemeasurementScore derived = RemeasurementScores.newRemeasurementScore(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceRemeasurementScore(RemeasurementScore item) {
        return StrictLeaseBaselinePolicies.strictLeaseBaselineBucket(item.netExposure());
    }
}
