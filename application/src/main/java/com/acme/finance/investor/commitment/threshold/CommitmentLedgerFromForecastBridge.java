package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.investor.capitalcall.estimate.CapitalCallCheckpointPolicies;
import com.acme.finance.investor.capitalcall.estimate.LegacyCapitalCallForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentLedgerFromForecastBridge {
    private CommitmentLedgerFromForecastBridge() {}

    public static Map<String, Double> summarizeLegacyCapitalCallForecastsForLedger(List<LegacyCapitalCallForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyCapitalCallForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentLedger> deriveCommitmentLedgersFromForecast(List<LegacyCapitalCallForecast> items) {
        List<CommitmentLedger> out = new ArrayList<>();
        for (LegacyCapitalCallForecast item : items) {
            CommitmentLedger derived = CommitmentLedgers.newCommitmentLedger(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveCommitmentLedger(CommitmentLedger item) {
        return CapitalCallCheckpointPolicies.capitalCallCheckpointWeight(5, true);
    }
}
