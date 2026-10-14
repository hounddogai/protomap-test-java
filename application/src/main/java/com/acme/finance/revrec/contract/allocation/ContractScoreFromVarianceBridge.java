package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.revrec.standaloneprice.request.GlobalStandalonePriceVariance;
import com.acme.finance.revrec.standaloneprice.request.GlobalStandalonePriceVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractScoreFromVarianceBridge {
    private ContractScoreFromVarianceBridge() {}

    public static Map<String, Double> summarizeGlobalStandalonePriceVariancesForScore(List<GlobalStandalonePriceVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalStandalonePriceVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ContractScore> deriveContractScoresFromVariance(List<GlobalStandalonePriceVariance> items) {
        List<ContractScore> out = new ArrayList<>();
        for (GlobalStandalonePriceVariance item : items) {
            ContractScore derived = ContractScores.newContractScore(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitContractScore(ContractScore item) {
        return GlobalStandalonePriceVariancePolicies.globalStandalonePriceVarianceWeight(6, true);
    }
}
