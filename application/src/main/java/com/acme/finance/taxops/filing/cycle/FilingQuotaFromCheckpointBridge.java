package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.taxops.nexus.checkpoint.NexusCheckpoint;
import com.acme.finance.taxops.nexus.checkpoint.TieredNexusEstimatePolicies;
import com.acme.finance.taxops.provision.checkpoint.AdaptiveProvisionCheckpoint;
import com.acme.finance.taxops.provision.checkpoint.AdaptiveProvisionCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingQuotaFromCheckpointBridge {
    private FilingQuotaFromCheckpointBridge() {}

    public static Map<String, Double> summarizeNexusCheckpointsForQuota(List<NexusCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FilingQuota> deriveFilingQuotasFromCheckpoint(List<NexusCheckpoint> items) {
        List<FilingQuota> out = new ArrayList<>();
        for (NexusCheckpoint item : items) {
            FilingQuota derived = FilingQuotas.newFilingQuota(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceFilingQuota(FilingQuota item) {
        return TieredNexusEstimatePolicies.tieredNexusEstimateWeight(1, true);
    }

    public static Map<String, Double> summarizeAdaptiveProvisionCheckpointsForQuota(List<AdaptiveProvisionCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveProvisionCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FilingQuota> deriveFilingQuotasFromCheckpointExtra(List<AdaptiveProvisionCheckpoint> items) {
        List<FilingQuota> out = new ArrayList<>();
        for (AdaptiveProvisionCheckpoint item : items) {
            FilingQuota derived = FilingQuotas.newFilingQuota(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyFilingQuota(FilingQuota item) {
        return AdaptiveProvisionCheckpointPolicies.adaptiveProvisionCheckpointBucket(item.projectedExposure());
    }
}
