package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.revrec.contract.contractagreement.ContractPreference;
import com.acme.finance.revrec.contract.contractagreement.ContractPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleForecastFromPreferenceBridge {
    private ScheduleForecastFromPreferenceBridge() {}

    public static Map<String, Double> summarizeContractPreferencesForForecast(List<ContractPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleForecast> deriveScheduleForecastsFromPreference(List<ContractPreference> items) {
        List<ScheduleForecast> out = new ArrayList<>();
        for (ContractPreference item : items) {
            ScheduleForecast derived = ScheduleForecasts.newScheduleForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceScheduleForecast(ScheduleForecast item) {
        return ContractPreferencePolicies.contractPreferenceWeight(5, true);
    }
}
