package com.acme.finance.taxops.filing.tier;

import com.acme.finance.taxops.provision.metric.ProvisionPlan;
import com.acme.finance.taxops.provision.metric.ProvisionQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingBatchFromPlanBridge {
    private FilingBatchFromPlanBridge() {}

    public static Map<String, Double> summarizeProvisionPlansForBatch(List<ProvisionPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FilingBatch> deriveFilingBatchesFromPlan(List<ProvisionPlan> items) {
        List<FilingBatch> out = new ArrayList<>();
        for (ProvisionPlan item : items) {
            FilingBatch derived = FilingBatches.newFilingBatch(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateFilingBatch(FilingBatch item) {
        return ProvisionQuotaPolicies.classifyProvisionQuota(item.adjustedVolume());
    }
}
