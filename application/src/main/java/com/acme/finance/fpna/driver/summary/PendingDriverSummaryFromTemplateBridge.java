package com.acme.finance.fpna.driver.summary;

import com.acme.finance.fpna.headcountplan.template.HeadcountPlanTemplate;
import com.acme.finance.fpna.headcountplan.template.LenientHeadcountPlanOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingDriverSummaryFromTemplateBridge {
    private PendingDriverSummaryFromTemplateBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanTemplatesForSummary(List<HeadcountPlanTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingDriverSummary> derivePendingDriverSummariesFromTemplate(List<HeadcountPlanTemplate> items) {
        List<PendingDriverSummary> out = new ArrayList<>();
        for (HeadcountPlanTemplate item : items) {
            PendingDriverSummary derived = PendingDriverSummaries.newPendingDriverSummary(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scorePendingDriverSummary(PendingDriverSummary item) {
        return LenientHeadcountPlanOverridePolicies.classifyLenientHeadcountPlanOverride(item.adjustedVolume());
    }
}
