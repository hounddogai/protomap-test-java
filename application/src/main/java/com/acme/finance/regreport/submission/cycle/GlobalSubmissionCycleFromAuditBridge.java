package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.regreport.statutoryreturn.returnsnapshot.LegacyStatutoryReturnSnapshotPolicies;
import com.acme.finance.regreport.statutoryreturn.returnsnapshot.RollingStatutoryReturnAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalSubmissionCycleFromAuditBridge {
    private GlobalSubmissionCycleFromAuditBridge() {}

    public static Map<String, Double> summarizeRollingStatutoryReturnAuditsForCycle(List<RollingStatutoryReturnAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingStatutoryReturnAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalSubmissionCycle> deriveGlobalSubmissionCyclesFromAudit(List<RollingStatutoryReturnAudit> items) {
        List<GlobalSubmissionCycle> out = new ArrayList<>();
        for (RollingStatutoryReturnAudit item : items) {
            GlobalSubmissionCycle derived = GlobalSubmissionCycles.newGlobalSubmissionCycle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreGlobalSubmissionCycle(GlobalSubmissionCycle item) {
        return LegacyStatutoryReturnSnapshotPolicies.normalizeLegacyStatutoryReturnSnapshotCode(item.getCode());
    }
}
