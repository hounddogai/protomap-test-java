package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.taxops.provision.preference.ProvisionForecast;
import com.acme.finance.taxops.provision.preference.RollingProvisionSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotAdjustmentFromForecastBridge {
    private TaxLotAdjustmentFromForecastBridge() {}

    public static Map<String, Double> summarizeProvisionForecastsForAdjustment(List<ProvisionForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotAdjustment> deriveTaxLotAdjustmentsFromForecast(List<ProvisionForecast> items) {
        List<TaxLotAdjustment> out = new ArrayList<>();
        for (ProvisionForecast item : items) {
            TaxLotAdjustment derived = TaxLotAdjustments.newTaxLotAdjustment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeTaxLotAdjustment(TaxLotAdjustment item) {
        return RollingProvisionSummaryPolicies.classifyRollingProvisionSummary(item.adjustedLoad());
    }
}
