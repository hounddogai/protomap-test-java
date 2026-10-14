package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.regreport.template.audit.TemplateMapping;
import com.acme.finance.regreport.template.audit.TemplateMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationMilestoneFromMappingBridge {
    private ValidationMilestoneFromMappingBridge() {}

    public static Map<String, Double> summarizeTemplateMappingsForMilestone(List<TemplateMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationMilestone> deriveValidationMilestonesFromMapping(List<TemplateMapping> items) {
        List<ValidationMilestone> out = new ArrayList<>();
        for (TemplateMapping item : items) {
            ValidationMilestone derived = ValidationMilestones.newValidationMilestone(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankValidationMilestone(ValidationMilestone item) {
        return TemplateMappingPolicies.templateMappingBucket(item.adjustedLoad());
    }
}
