package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.leasing.remeasurement.score.LenientRemeasurementForecastPolicies;
import com.acme.finance.leasing.remeasurement.score.RemeasurementScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredPaymentScheduleRollupFromScoreBridge {
    private TieredPaymentScheduleRollupFromScoreBridge() {}

    public static Map<String, Double> summarizeRemeasurementScoresForRollup(List<RemeasurementScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredPaymentScheduleRollup> deriveTieredPaymentScheduleRollupsFromScore(List<RemeasurementScore> items) {
        List<TieredPaymentScheduleRollup> out = new ArrayList<>();
        for (RemeasurementScore item : items) {
            TieredPaymentScheduleRollup derived = TieredPaymentScheduleRollups.newTieredPaymentScheduleRollup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeTieredPaymentScheduleRollup(TieredPaymentScheduleRollup item) {
        return LenientRemeasurementForecastPolicies.lenientRemeasurementForecastBucket(item.projectedTotal());
    }
}
