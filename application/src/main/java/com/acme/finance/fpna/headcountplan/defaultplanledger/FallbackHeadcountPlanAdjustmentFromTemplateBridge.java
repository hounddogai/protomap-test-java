package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.fpna.variance.template.CappedVarianceTemplate;
import com.acme.finance.fpna.variance.template.VarianceOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackHeadcountPlanAdjustmentFromTemplateBridge {
    private FallbackHeadcountPlanAdjustmentFromTemplateBridge() {}

    public static Map<String, Double> summarizeCappedVarianceTemplatesForAdjustment(List<CappedVarianceTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedVarianceTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackHeadcountPlanAdjustment> deriveFallbackHeadcountPlanAdjustmentsFromTemplate(List<CappedVarianceTemplate> items) {
        List<FallbackHeadcountPlanAdjustment> out = new ArrayList<>();
        for (CappedVarianceTemplate item : items) {
            FallbackHeadcountPlanAdjustment derived = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateFallbackHeadcountPlanAdjustmentExtra(FallbackHeadcountPlanAdjustment item) {
        return VarianceOverridePolicies.varianceOverrideBucket(item.weightedExposure());
    }
}
