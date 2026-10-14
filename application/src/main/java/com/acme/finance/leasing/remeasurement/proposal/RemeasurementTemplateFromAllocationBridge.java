package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.leasing.rightofuse.checkpoint.PendingRightOfUseAllocation;
import com.acme.finance.leasing.rightofuse.checkpoint.RightOfUseCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementTemplateFromAllocationBridge {
    private RemeasurementTemplateFromAllocationBridge() {}

    public static Map<String, Double> summarizePendingRightOfUseAllocationsForTemplate(List<PendingRightOfUseAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRightOfUseAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementTemplate> deriveRemeasurementTemplatesFromAllocation(List<PendingRightOfUseAllocation> items) {
        List<RemeasurementTemplate> out = new ArrayList<>();
        for (PendingRightOfUseAllocation item : items) {
            RemeasurementTemplate derived = RemeasurementTemplates.newRemeasurementTemplate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateRemeasurementTemplate(RemeasurementTemplate item) {
        return RightOfUseCheckpointPolicies.rightOfUseCheckpointWeight(2, true);
    }
}
