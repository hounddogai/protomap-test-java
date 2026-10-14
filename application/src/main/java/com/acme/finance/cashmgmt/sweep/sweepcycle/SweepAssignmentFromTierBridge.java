package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.cashmgmt.bankstatement.variance.BankStatementTier;
import com.acme.finance.cashmgmt.bankstatement.variance.BankStatementVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepAssignmentFromTierBridge {
    private SweepAssignmentFromTierBridge() {}

    public static Map<String, Double> summarizeBankStatementTiersForAssignment(List<BankStatementTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SweepAssignment> deriveSweepAssignmentsFromTier(List<BankStatementTier> items) {
        List<SweepAssignment> out = new ArrayList<>();
        for (BankStatementTier item : items) {
            SweepAssignment derived = SweepAssignments.newSweepAssignment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankSweepAssignment(SweepAssignment item) {
        return BankStatementVariancePolicies.bankStatementVarianceWeight(1, true);
    }
}
