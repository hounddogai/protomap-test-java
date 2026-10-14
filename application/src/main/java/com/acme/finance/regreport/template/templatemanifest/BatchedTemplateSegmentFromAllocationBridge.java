package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.regreport.validation.validationrequest.ValidationAllocation;
import com.acme.finance.regreport.validation.validationrequest.ValidationAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedTemplateSegmentFromAllocationBridge {
    private BatchedTemplateSegmentFromAllocationBridge() {}

    public static Map<String, Double> summarizeValidationAllocationsForSegment(List<ValidationAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedTemplateSegment> deriveBatchedTemplateSegmentsFromAllocation(List<ValidationAllocation> items) {
        List<BatchedTemplateSegment> out = new ArrayList<>();
        for (ValidationAllocation item : items) {
            BatchedTemplateSegment derived = BatchedTemplateSegments.newBatchedTemplateSegment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileBatchedTemplateSegment(BatchedTemplateSegment item) {
        return ValidationAllocationPolicies.classifyValidationAllocation(item.projectedLoad());
    }
}
