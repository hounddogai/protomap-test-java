package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.taxops.taxreturn.snapshot.PendingTaxReturnTemplate;
import com.acme.finance.taxops.taxreturn.snapshot.RollingTaxReturnSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveProvisionCheckpointFromTemplateBridge {
    private AdaptiveProvisionCheckpointFromTemplateBridge() {}

    public static Map<String, Double> summarizePendingTaxReturnTemplatesForCheckpoint(List<PendingTaxReturnTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingTaxReturnTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveProvisionCheckpoint> deriveAdaptiveProvisionCheckpointsFromTemplate(List<PendingTaxReturnTemplate> items) {
        List<AdaptiveProvisionCheckpoint> out = new ArrayList<>();
        for (PendingTaxReturnTemplate item : items) {
            AdaptiveProvisionCheckpoint derived = AdaptiveProvisionCheckpoints.newAdaptiveProvisionCheckpoint(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveAdaptiveProvisionCheckpoint(AdaptiveProvisionCheckpoint item) {
        return RollingTaxReturnSnapshotPolicies.rollingTaxReturnSnapshotWeight(6, true);
    }
}
