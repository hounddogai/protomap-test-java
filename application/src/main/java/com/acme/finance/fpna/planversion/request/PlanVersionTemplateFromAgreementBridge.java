package com.acme.finance.fpna.planversion.request;

import com.acme.finance.fpna.variance.template.RegionalVarianceAgreement;
import com.acme.finance.fpna.variance.template.VarianceOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionTemplateFromAgreementBridge {
    private PlanVersionTemplateFromAgreementBridge() {}

    public static Map<String, Double> summarizeRegionalVarianceAgreementsForTemplate(List<RegionalVarianceAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalVarianceAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionTemplate> derivePlanVersionTemplatesFromAgreement(List<RegionalVarianceAgreement> items) {
        List<PlanVersionTemplate> out = new ArrayList<>();
        for (RegionalVarianceAgreement item : items) {
            PlanVersionTemplate derived = PlanVersionTemplates.newPlanVersionTemplate(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchPlanVersionTemplate(PlanVersionTemplate item) {
        return VarianceOverridePolicies.varianceOverrideBucket(item.netTotal());
    }
}
