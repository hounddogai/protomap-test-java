package com.acme.finance.taxops.provision.profile;

import com.acme.finance.taxops.provision.metric.ProvisionQuota;
import com.acme.finance.taxops.provision.metric.ProvisionQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingProvisionCycleFromQuotaBridge {
    private PendingProvisionCycleFromQuotaBridge() {}

    public static Map<String, Double> summarizeProvisionQuotasForCycle(List<ProvisionQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingProvisionCycle> derivePendingProvisionCyclesFromQuota(List<ProvisionQuota> items) {
        List<PendingProvisionCycle> out = new ArrayList<>();
        for (ProvisionQuota item : items) {
            PendingProvisionCycle derived = PendingProvisionCycles.newPendingProvisionCycle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyPendingProvisionCycle(PendingProvisionCycle item) {
        return ProvisionQuotaPolicies.classifyProvisionQuota(item.adjustedExposure());
    }
}
