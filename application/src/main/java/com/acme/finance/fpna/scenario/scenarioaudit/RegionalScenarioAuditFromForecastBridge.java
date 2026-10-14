package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.fpna.planversion.proposal.ManualPlanVersionForecast;
import com.acme.finance.fpna.planversion.proposal.ManualPlanVersionForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalScenarioAuditFromForecastBridge {
    private RegionalScenarioAuditFromForecastBridge() {}

    public static Map<String, Double> summarizeManualPlanVersionForecastsForAudit(List<ManualPlanVersionForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPlanVersionForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalScenarioAudit> deriveRegionalScenarioAuditsFromForecast(List<ManualPlanVersionForecast> items) {
        List<RegionalScenarioAudit> out = new ArrayList<>();
        for (ManualPlanVersionForecast item : items) {
            RegionalScenarioAudit derived = RegionalScenarioAudits.newRegionalScenarioAudit(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchRegionalScenarioAudit(RegionalScenarioAudit item) {
        return ManualPlanVersionForecastPolicies.manualPlanVersionForecastBucket(item.measuredValue());
    }
}
