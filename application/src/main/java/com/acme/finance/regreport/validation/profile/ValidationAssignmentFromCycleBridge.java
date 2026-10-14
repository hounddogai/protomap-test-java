package com.acme.finance.regreport.validation.profile;

import com.acme.finance.regreport.template.assignment.BatchedTemplateCycle;
import com.acme.finance.regreport.template.assignment.TemplateAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationAssignmentFromCycleBridge {
    private ValidationAssignmentFromCycleBridge() {}

    public static Map<String, Double> summarizeBatchedTemplateCyclesForAssignment(List<BatchedTemplateCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedTemplateCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationAssignment> deriveValidationAssignmentsFromCycle(List<BatchedTemplateCycle> items) {
        List<ValidationAssignment> out = new ArrayList<>();
        for (BatchedTemplateCycle item : items) {
            ValidationAssignment derived = ValidationAssignments.newValidationAssignment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyValidationAssignment(ValidationAssignment item) {
        return TemplateAssignmentPolicies.classifyTemplateAssignment(item.weightedValue());
    }
}
