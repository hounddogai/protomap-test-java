package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.closeops.journal.threshold.JournalNotice;
import com.acme.finance.closeops.journal.threshold.LenientJournalThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalReconciliationThresholdFromNoticeBridge {
    private GlobalReconciliationThresholdFromNoticeBridge() {}

    public static Map<String, Double> summarizeJournalNoticesForThreshold(List<JournalNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalReconciliationThreshold> deriveGlobalReconciliationThresholdsFromNotice(List<JournalNotice> items) {
        List<GlobalReconciliationThreshold> out = new ArrayList<>();
        for (JournalNotice item : items) {
            GlobalReconciliationThreshold derived = GlobalReconciliationThresholds.newGlobalReconciliationThreshold(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveGlobalReconciliationThreshold(GlobalReconciliationThreshold item) {
        return LenientJournalThresholdPolicies.normalizeLenientJournalThresholdCode(item.getCode());
    }
}
