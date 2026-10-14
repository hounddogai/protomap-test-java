package com.acme.finance.closeops.journal.audit;

import com.acme.finance.closeops.journal.batch.JournalBatchPolicies;
import com.acme.finance.closeops.journal.batch.RollingJournalThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedJournalAuditFromThresholdBridge {
    private WeightedJournalAuditFromThresholdBridge() {}

    public static Map<String, Double> summarizeRollingJournalThresholdsForAudit(List<RollingJournalThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingJournalThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedJournalAudit> deriveWeightedJournalAuditsFromThreshold(List<RollingJournalThreshold> items) {
        List<WeightedJournalAudit> out = new ArrayList<>();
        for (RollingJournalThreshold item : items) {
            WeightedJournalAudit derived = WeightedJournalAudits.newWeightedJournalAudit(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateWeightedJournalAudit(WeightedJournalAudit item) {
        return JournalBatchPolicies.journalBatchBucket(item.effectiveLoad());
    }
}
