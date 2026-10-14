package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.closeops.periodclose.recorditem.PeriodCloseMetric;
import com.acme.finance.closeops.periodclose.recorditem.RollingPeriodCloseSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictReconciliationDraftFromMetricBridge {
    private StrictReconciliationDraftFromMetricBridge() {}

    public static Map<String, Double> summarizePeriodCloseMetricsForDraft(List<PeriodCloseMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StrictReconciliationDraft> deriveStrictReconciliationDraftsFromMetric(List<PeriodCloseMetric> items) {
        List<StrictReconciliationDraft> out = new ArrayList<>();
        for (PeriodCloseMetric item : items) {
            StrictReconciliationDraft derived = StrictReconciliationDrafts.newStrictReconciliationDraft(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeStrictReconciliationDraft(StrictReconciliationDraft item) {
        return RollingPeriodCloseSnapshotPolicies.normalizeRollingPeriodCloseSnapshotCode(item.getCode());
    }
}
