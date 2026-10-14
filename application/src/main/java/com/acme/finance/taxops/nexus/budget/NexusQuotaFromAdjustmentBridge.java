package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.taxops.withholding.manifest.BatchedWithholdingNoticePolicies;
import com.acme.finance.taxops.withholding.manifest.WithholdingAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusQuotaFromAdjustmentBridge {
    private NexusQuotaFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeWithholdingAdjustmentsForQuota(List<WithholdingAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<NexusQuota> deriveNexusQuotasFromAdjustment(List<WithholdingAdjustment> items) {
        List<NexusQuota> out = new ArrayList<>();
        for (WithholdingAdjustment item : items) {
            NexusQuota derived = NexusQuotas.newNexusQuota(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateNexusQuota(NexusQuota item) {
        return BatchedWithholdingNoticePolicies.classifyBatchedWithholdingNotice(item.netValue());
    }
}
