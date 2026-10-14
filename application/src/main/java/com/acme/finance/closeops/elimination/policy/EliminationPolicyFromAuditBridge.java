package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.closeops.accrual.adjustment.AccrualAudit;
import com.acme.finance.closeops.accrual.adjustment.ManualAccrualWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationPolicyFromAuditBridge {
    private EliminationPolicyFromAuditBridge() {}

    public static Map<String, Double> summarizeAccrualAuditsForPolicy(List<AccrualAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationPolicy> deriveEliminationPoliciesFromAudit(List<AccrualAudit> items) {
        List<EliminationPolicy> out = new ArrayList<>();
        for (AccrualAudit item : items) {
            EliminationPolicy derived = EliminationPolicies.newEliminationPolicy(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyEliminationPolicy(EliminationPolicy item) {
        return ManualAccrualWindowPolicies.manualAccrualWindowWeight(9, true);
    }
}
