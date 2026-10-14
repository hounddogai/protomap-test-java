package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.taxops.provision.agreement.PendingProvisionCheckpoint;
import com.acme.finance.taxops.provision.agreement.PendingProvisionCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingMappingFromCheckpointBridge {
    private WithholdingMappingFromCheckpointBridge() {}

    public static Map<String, Double> summarizePendingProvisionCheckpointsForMapping(List<PendingProvisionCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingProvisionCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingMapping> deriveWithholdingMappingsFromCheckpoint(List<PendingProvisionCheckpoint> items) {
        List<WithholdingMapping> out = new ArrayList<>();
        for (PendingProvisionCheckpoint item : items) {
            WithholdingMapping derived = WithholdingMappings.newWithholdingMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreWithholdingMapping(WithholdingMapping item) {
        return PendingProvisionCheckpointPolicies.classifyPendingProvisionCheckpoint(item.measuredValue());
    }
}
