package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.credit.exposure.audit.ExposureAudit;
import com.acme.finance.credit.exposure.audit.LegacyExposureThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCollateralMetricFromAuditBridge {
    private PendingCollateralMetricFromAuditBridge() {}

    public static Map<String, Double> summarizeExposureAuditsForMetric(List<ExposureAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCollateralMetric> derivePendingCollateralMetricsFromAudit(List<ExposureAudit> items) {
        List<PendingCollateralMetric> out = new ArrayList<>();
        for (ExposureAudit item : items) {
            PendingCollateralMetric derived = PendingCollateralMetrics.newPendingCollateralMetric(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitPendingCollateralMetric(PendingCollateralMetric item) {
        return LegacyExposureThresholdPolicies.classifyLegacyExposureThreshold(item.netLoad());
    }
}
