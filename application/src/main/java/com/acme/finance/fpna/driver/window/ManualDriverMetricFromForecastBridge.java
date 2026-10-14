package com.acme.finance.fpna.driver.window;

import com.acme.finance.fpna.headcountplan.planledger.HeadcountPlanForecast;
import com.acme.finance.fpna.headcountplan.planledger.PendingHeadcountPlanLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualDriverMetricFromForecastBridge {
    private ManualDriverMetricFromForecastBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanForecastsForMetric(List<HeadcountPlanForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualDriverMetric> deriveManualDriverMetricsFromForecast(List<HeadcountPlanForecast> items) {
        List<ManualDriverMetric> out = new ArrayList<>();
        for (HeadcountPlanForecast item : items) {
            ManualDriverMetric derived = ManualDriverMetrics.newManualDriverMetric(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectManualDriverMetric(ManualDriverMetric item) {
        return PendingHeadcountPlanLedgerPolicies.normalizePendingHeadcountPlanLedgerCode(item.getCode());
    }
}
