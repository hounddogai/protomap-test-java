package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.fpna.scenario.forecast.AdaptiveScenarioSchedulePolicies;
import com.acme.finance.fpna.scenario.forecast.ScenarioForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioLedgerFromForecastBridge {
    private ScenarioLedgerFromForecastBridge() {}

    public static Map<String, Double> summarizeScenarioForecastsForLedger(List<ScenarioForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioLedger> deriveScenarioLedgersFromForecast(List<ScenarioForecast> items) {
        List<ScenarioLedger> out = new ArrayList<>();
        for (ScenarioForecast item : items) {
            ScenarioLedger derived = ScenarioLedgers.newScenarioLedger(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleScenarioLedger(ScenarioLedger item) {
        return AdaptiveScenarioSchedulePolicies.normalizeAdaptiveScenarioScheduleCode(item.getCode());
    }
}
