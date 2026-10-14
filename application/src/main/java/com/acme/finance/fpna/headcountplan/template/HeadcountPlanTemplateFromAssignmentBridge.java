package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.fpna.variance.draft.LenientVarianceAssignment;
import com.acme.finance.fpna.variance.draft.VarianceDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanTemplateFromAssignmentBridge {
    private HeadcountPlanTemplateFromAssignmentBridge() {}

    public static Map<String, Double> summarizeLenientVarianceAssignmentsForTemplate(List<LenientVarianceAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientVarianceAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanTemplate> deriveHeadcountPlanTemplatesFromAssignment(List<LenientVarianceAssignment> items) {
        List<HeadcountPlanTemplate> out = new ArrayList<>();
        for (LenientVarianceAssignment item : items) {
            HeadcountPlanTemplate derived = HeadcountPlanTemplates.newHeadcountPlanTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileHeadcountPlanTemplate(HeadcountPlanTemplate item) {
        return VarianceDraftPolicies.varianceDraftWeight(9, true);
    }
}
