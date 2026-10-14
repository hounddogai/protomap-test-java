package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.fpna.scenario.template.ScenarioSchedulePolicies;
import com.acme.finance.fpna.scenario.template.ScenarioTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanLedgerFromTemplateBridge {
    private HeadcountPlanLedgerFromTemplateBridge() {}

    public static Map<String, Double> summarizeScenarioTemplatesForLedger(List<ScenarioTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanLedger> deriveHeadcountPlanLedgersFromTemplate(List<ScenarioTemplate> items) {
        List<HeadcountPlanLedger> out = new ArrayList<>();
        for (ScenarioTemplate item : items) {
            HeadcountPlanLedger derived = HeadcountPlanLedgers.newHeadcountPlanLedger(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignHeadcountPlanLedger(HeadcountPlanLedger item) {
        return ScenarioSchedulePolicies.scenarioScheduleWeight(9, true);
    }
}
