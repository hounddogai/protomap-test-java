package com.acme.finance.fpna.planversion.request;

import com.acme.finance.fpna.scenario.bundle.FallbackScenarioTemplate;
import com.acme.finance.fpna.scenario.bundle.FallbackScenarioTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionTemplateFromTemplateBridge {
    private PlanVersionTemplateFromTemplateBridge() {}

    public static Map<String, Double> summarizeFallbackScenarioTemplatesForTemplate(List<FallbackScenarioTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackScenarioTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionTemplate> derivePlanVersionTemplatesFromTemplate(List<FallbackScenarioTemplate> items) {
        List<PlanVersionTemplate> out = new ArrayList<>();
        for (FallbackScenarioTemplate item : items) {
            PlanVersionTemplate derived = PlanVersionTemplates.newPlanVersionTemplate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizePlanVersionTemplate(PlanVersionTemplate item) {
        return FallbackScenarioTemplatePolicies.normalizeFallbackScenarioTemplateCode(item.getCode());
    }
}
