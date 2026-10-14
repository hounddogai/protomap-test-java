package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.revrec.contract.quota.DefaultContractGroup;
import com.acme.finance.revrec.contract.quota.DefaultContractGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractScoreFromGroupBridge {
    private ContractScoreFromGroupBridge() {}

    public static Map<String, Double> summarizeDefaultContractGroupsForScore(List<DefaultContractGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultContractGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ContractScore> deriveContractScoresFromGroup(List<DefaultContractGroup> items) {
        List<ContractScore> out = new ArrayList<>();
        for (DefaultContractGroup item : items) {
            ContractScore derived = ContractScores.newContractScore(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveContractScore(ContractScore item) {
        return DefaultContractGroupPolicies.defaultContractGroupBucket(item.projectedValue());
    }
}
