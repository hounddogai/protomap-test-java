package com.acme.finance.taxops.provision.metric;

import com.acme.finance.taxops.provision.agreement.PendingProvisionCheckpointPolicies;
import com.acme.finance.taxops.provision.agreement.ProvisionMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionQuotaFromMappingBridge {
    private ProvisionQuotaFromMappingBridge() {}

    public static Map<String, Double> summarizeProvisionMappingsForQuota(List<ProvisionMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionQuota> deriveProvisionQuotasFromMapping(List<ProvisionMapping> items) {
        List<ProvisionQuota> out = new ArrayList<>();
        for (ProvisionMapping item : items) {
            ProvisionQuota derived = ProvisionQuotas.newProvisionQuota(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeProvisionQuota(ProvisionQuota item) {
        return PendingProvisionCheckpointPolicies.classifyPendingProvisionCheckpoint(item.weightedLoad());
    }
}
