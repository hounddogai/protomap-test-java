package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.fpna.headcountplan.claim.FallbackHeadcountPlanSummaryPolicies;
import com.acme.finance.fpna.headcountplan.claim.RollingHeadcountPlanTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalDriverMilestoneFromTemplateBridge {
    private RegionalDriverMilestoneFromTemplateBridge() {}

    public static Map<String, Double> summarizeRollingHeadcountPlanTemplatesForMilestone(List<RollingHeadcountPlanTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingHeadcountPlanTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalDriverMilestone> deriveRegionalDriverMilestonesFromTemplate(List<RollingHeadcountPlanTemplate> items) {
        List<RegionalDriverMilestone> out = new ArrayList<>();
        for (RollingHeadcountPlanTemplate item : items) {
            RegionalDriverMilestone derived = RegionalDriverMilestones.newRegionalDriverMilestone(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleRegionalDriverMilestone(RegionalDriverMilestone item) {
        return FallbackHeadcountPlanSummaryPolicies.classifyFallbackHeadcountPlanSummary(item.effectiveTotal());
    }
}
