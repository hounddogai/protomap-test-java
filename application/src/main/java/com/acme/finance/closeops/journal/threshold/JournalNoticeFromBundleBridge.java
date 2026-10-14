package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.closeops.reconciliation.bundle.FallbackReconciliationCyclePolicies;
import com.acme.finance.closeops.reconciliation.bundle.ReconciliationBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalNoticeFromBundleBridge {
    private JournalNoticeFromBundleBridge() {}

    public static Map<String, Double> summarizeReconciliationBundlesForNotice(List<ReconciliationBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<JournalNotice> deriveJournalNoticesFromBundle(List<ReconciliationBundle> items) {
        List<JournalNotice> out = new ArrayList<>();
        for (ReconciliationBundle item : items) {
            JournalNotice derived = JournalNotices.newJournalNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankJournalNotice(JournalNotice item) {
        return FallbackReconciliationCyclePolicies.classifyFallbackReconciliationCycle(item.projectedVolume());
    }
}
