package com.acme.finance.closeops.journal.preference;

import com.acme.finance.closeops.accrual.quota.AccrualSlot;
import com.acme.finance.closeops.accrual.quota.PendingAccrualQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingJournalAuditFromSlotBridge {
    private PendingJournalAuditFromSlotBridge() {}

    public static Map<String, Double> summarizeAccrualSlotsForAudit(List<AccrualSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingJournalAudit> derivePendingJournalAuditsFromSlot(List<AccrualSlot> items) {
        List<PendingJournalAudit> out = new ArrayList<>();
        for (AccrualSlot item : items) {
            PendingJournalAudit derived = PendingJournalAudits.newPendingJournalAudit(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcilePendingJournalAudit(PendingJournalAudit item) {
        return PendingAccrualQuotaPolicies.classifyPendingAccrualQuota(item.effectiveTotal());
    }
}
