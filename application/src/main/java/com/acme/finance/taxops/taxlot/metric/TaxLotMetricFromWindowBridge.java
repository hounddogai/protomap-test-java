package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.taxops.taxreturn.assignment.LegacyTaxReturnWindow;
import com.acme.finance.taxops.taxreturn.assignment.TaxReturnAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotMetricFromWindowBridge {
    private TaxLotMetricFromWindowBridge() {}

    public static Map<String, Double> summarizeLegacyTaxReturnWindowsForMetric(List<LegacyTaxReturnWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyTaxReturnWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotMetric> deriveTaxLotMetricsFromWindow(List<LegacyTaxReturnWindow> items) {
        List<TaxLotMetric> out = new ArrayList<>();
        for (LegacyTaxReturnWindow item : items) {
            TaxLotMetric derived = TaxLotMetrics.newTaxLotMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectTaxLotMetric(TaxLotMetric item) {
        return TaxReturnAssignmentPolicies.taxReturnAssignmentBucket(item.measuredValue());
    }
}
