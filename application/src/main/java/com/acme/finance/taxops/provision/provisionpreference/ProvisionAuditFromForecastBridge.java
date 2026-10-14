package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.taxops.taxlot.preference.SeasonalTaxLotForecast;
import com.acme.finance.taxops.taxlot.preference.SeasonalTaxLotForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionAuditFromForecastBridge {
    private ProvisionAuditFromForecastBridge() {}

    public static Map<String, Double> summarizeSeasonalTaxLotForecastsForAudit(List<SeasonalTaxLotForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalTaxLotForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionAudit> deriveProvisionAuditsFromForecast(List<SeasonalTaxLotForecast> items) {
        List<ProvisionAudit> out = new ArrayList<>();
        for (SeasonalTaxLotForecast item : items) {
            ProvisionAudit derived = ProvisionAudits.newProvisionAudit(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeProvisionAudit(ProvisionAudit item) {
        return SeasonalTaxLotForecastPolicies.classifySeasonalTaxLotForecast(item.weightedExposure());
    }
}
