package com.acme.finance.regreport.template.audit;

import com.acme.finance.regreport.validation.policy.TieredValidationSegment;
import com.acme.finance.regreport.validation.policy.TieredValidationSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateAuditFromSegmentBridge {
    private TemplateAuditFromSegmentBridge() {}

    public static Map<String, Double> summarizeTieredValidationSegmentsForAudit(List<TieredValidationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredValidationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateAudit> deriveTemplateAuditsFromSegment(List<TieredValidationSegment> items) {
        List<TemplateAudit> out = new ArrayList<>();
        for (TieredValidationSegment item : items) {
            TemplateAudit derived = TemplateAudits.newTemplateAudit(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyTemplateAudit(TemplateAudit item) {
        return TieredValidationSegmentPolicies.tieredValidationSegmentBucket(item.weightedLoad());
    }
}
