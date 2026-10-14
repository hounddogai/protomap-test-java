package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.spendctl.policybreach.rollup.ManualPolicyBreachRecord;
import com.acme.finance.spendctl.policybreach.rollup.ManualPolicyBreachRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedSpendLimitProposalFromRecordBridge {
    private WeightedSpendLimitProposalFromRecordBridge() {}

    public static Map<String, Double> summarizeManualPolicyBreachRecordsForProposal(List<ManualPolicyBreachRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPolicyBreachRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedSpendLimitProposal> deriveWeightedSpendLimitProposalsFromRecord(List<ManualPolicyBreachRecord> items) {
        List<WeightedSpendLimitProposal> out = new ArrayList<>();
        for (ManualPolicyBreachRecord item : items) {
            WeightedSpendLimitProposal derived = WeightedSpendLimitProposals.newWeightedSpendLimitProposal(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreWeightedSpendLimitProposal(WeightedSpendLimitProposal item) {
        return ManualPolicyBreachRecordPolicies.manualPolicyBreachRecordWeight(6, true);
    }
}
