package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.regreport.template.templatemanifest.BatchedTemplateSegment;
import com.acme.finance.regreport.template.templatemanifest.TemplatePolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationReservationFromSegmentBridge {
    private ValidationReservationFromSegmentBridge() {}

    public static Map<String, Double> summarizeBatchedTemplateSegmentsForReservation(List<BatchedTemplateSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedTemplateSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationReservation> deriveValidationReservationsFromSegment(List<BatchedTemplateSegment> items) {
        List<ValidationReservation> out = new ArrayList<>();
        for (BatchedTemplateSegment item : items) {
            ValidationReservation derived = ValidationReservations.newValidationReservation(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateValidationReservation(ValidationReservation item) {
        return TemplatePolicyPolicies.templatePolicyBucket(item.effectiveValue());
    }
}
