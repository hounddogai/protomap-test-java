package com.acme.finance.credit.exposure.claim;

import com.acme.finance.credit.creditline.bundle.CreditLineBundlePolicies;
import com.acme.finance.credit.creditline.bundle.StrictCreditLineScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureMetricFromScoreBridge {
    private ExposureMetricFromScoreBridge() {}

    public static Map<String, Double> summarizeStrictCreditLineScoresForMetric(List<StrictCreditLineScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictCreditLineScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureMetric> deriveExposureMetricsFromScore(List<StrictCreditLineScore> items) {
        List<ExposureMetric> out = new ArrayList<>();
        for (StrictCreditLineScore item : items) {
            ExposureMetric derived = ExposureMetrics.newExposureMetric(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeExposureMetric(ExposureMetric item) {
        return CreditLineBundlePolicies.normalizeCreditLineBundleCode(item.getCode());
    }
}
