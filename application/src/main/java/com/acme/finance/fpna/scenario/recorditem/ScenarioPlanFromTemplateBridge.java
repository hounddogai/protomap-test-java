package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.fpna.variance.template.CappedVarianceTemplate;
import com.acme.finance.fpna.variance.template.CappedVarianceTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioPlanFromTemplateBridge {
    private ScenarioPlanFromTemplateBridge() {}

    public static Map<String, Double> summarizeCappedVarianceTemplatesForPlan(List<CappedVarianceTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedVarianceTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioPlan> deriveScenarioPlansFromTemplate(List<CappedVarianceTemplate> items) {
        List<ScenarioPlan> out = new ArrayList<>();
        for (CappedVarianceTemplate item : items) {
            ScenarioPlan derived = ScenarioPlans.newScenarioPlan(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyScenarioPlan(ScenarioPlan item) {
        return CappedVarianceTemplatePolicies.normalizeCappedVarianceTemplateCode(item.getCode());
    }
}
