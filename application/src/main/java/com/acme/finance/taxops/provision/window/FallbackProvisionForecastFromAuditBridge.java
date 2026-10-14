package com.acme.finance.taxops.provision.window;

import com.acme.finance.taxops.taxreturn.audit.StrictTaxReturnAudit;
import com.acme.finance.taxops.taxreturn.audit.TaxReturnCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackProvisionForecastFromAuditBridge {
    private FallbackProvisionForecastFromAuditBridge() {}

    public static Map<String, Double> summarizeStrictTaxReturnAuditsForForecast(List<StrictTaxReturnAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictTaxReturnAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackProvisionForecast> deriveFallbackProvisionForecastsFromAudit(List<StrictTaxReturnAudit> items) {
        List<FallbackProvisionForecast> out = new ArrayList<>();
        for (StrictTaxReturnAudit item : items) {
            FallbackProvisionForecast derived = FallbackProvisionForecasts.newFallbackProvisionForecast(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeFallbackProvisionForecast(FallbackProvisionForecast item) {
        return TaxReturnCheckpointPolicies.taxReturnCheckpointBucket(item.weightedLoad());
    }
}
