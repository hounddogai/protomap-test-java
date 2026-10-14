package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.cashmgmt.forecast.policy.ForecastProposalPolicies;
import com.acme.finance.cashmgmt.forecast.policy.ForecastScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackBankStatementRecordFromScoreBridge {
    private FallbackBankStatementRecordFromScoreBridge() {}

    public static Map<String, Double> summarizeForecastScoresForRecord(List<ForecastScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackBankStatementRecord> deriveFallbackBankStatementRecordsFromScore(List<ForecastScore> items) {
        List<FallbackBankStatementRecord> out = new ArrayList<>();
        for (ForecastScore item : items) {
            FallbackBankStatementRecord derived = FallbackBankStatementRecords.newFallbackBankStatementRecord(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeFallbackBankStatementRecord(FallbackBankStatementRecord item) {
        return ForecastProposalPolicies.forecastProposalWeight(9, true);
    }
}
