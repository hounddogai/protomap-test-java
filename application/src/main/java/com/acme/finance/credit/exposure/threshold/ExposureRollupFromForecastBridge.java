package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.credit.covenant.target.CovenantForecast;
import com.acme.finance.credit.covenant.target.CovenantLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureRollupFromForecastBridge {
    private ExposureRollupFromForecastBridge() {}

    public static Map<String, Double> summarizeCovenantForecastsForRollup(List<CovenantForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureRollup> deriveExposureRollupsFromForecast(List<CovenantForecast> items) {
        List<ExposureRollup> out = new ArrayList<>();
        for (CovenantForecast item : items) {
            ExposureRollup derived = ExposureRollups.newExposureRollup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planExposureRollup(ExposureRollup item) {
        return CovenantLedgerPolicies.normalizeCovenantLedgerCode(item.getCode());
    }
}
