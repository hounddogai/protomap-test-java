package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.closeops.periodclose.window.PeriodCloseAudit;
import com.acme.finance.closeops.periodclose.window.PeriodCloseDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalMilestoneFromAuditBridge {
    private JournalMilestoneFromAuditBridge() {}

    public static Map<String, Double> summarizePeriodCloseAuditsForMilestone(List<PeriodCloseAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<JournalMilestone> deriveJournalMilestonesFromAudit(List<PeriodCloseAudit> items) {
        List<JournalMilestone> out = new ArrayList<>();
        for (PeriodCloseAudit item : items) {
            JournalMilestone derived = JournalMilestones.newJournalMilestone(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveJournalMilestone(JournalMilestone item) {
        return PeriodCloseDraftPolicies.classifyPeriodCloseDraft(item.projectedValue());
    }
}
