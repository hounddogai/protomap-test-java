package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.cashmgmt.pool.mapping.PoolMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastAgreementFromMappingBridge {
    private ForecastAgreementFromMappingBridge() {}

    public static Map<String, Double> summarizePoolMappingsForAgreement(List<PoolMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastAgreement> deriveForecastAgreementsFromMapping(List<PoolMapping> items) {
        List<ForecastAgreement> out = new ArrayList<>();
        for (PoolMapping item : items) {
            ForecastAgreement derived = ForecastAgreements.newForecastAgreement(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }
}
