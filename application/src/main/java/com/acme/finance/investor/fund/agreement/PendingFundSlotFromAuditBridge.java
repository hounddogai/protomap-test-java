package com.acme.finance.investor.fund.agreement;

import com.acme.finance.investor.commitment.audit.DefaultCommitmentAudit;
import com.acme.finance.investor.commitment.audit.DefaultCommitmentAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingFundSlotFromAuditBridge {
    private PendingFundSlotFromAuditBridge() {}

    public static Map<String, Double> summarizeDefaultCommitmentAuditsForSlot(List<DefaultCommitmentAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultCommitmentAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingFundSlot> derivePendingFundSlotsFromAudit(List<DefaultCommitmentAudit> items) {
        List<PendingFundSlot> out = new ArrayList<>();
        for (DefaultCommitmentAudit item : items) {
            PendingFundSlot derived = PendingFundSlots.newPendingFundSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchPendingFundSlot(PendingFundSlot item) {
        return DefaultCommitmentAuditPolicies.defaultCommitmentAuditBucket(item.projectedValue());
    }
}
