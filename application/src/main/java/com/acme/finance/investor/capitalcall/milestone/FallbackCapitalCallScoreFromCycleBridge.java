package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.investor.commitment.cycle.LenientCommitmentCyclePolicies;
import com.acme.finance.investor.commitment.cycle.SeasonalCommitmentCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCapitalCallScoreFromCycleBridge {
    private FallbackCapitalCallScoreFromCycleBridge() {}

    public static Map<String, Double> summarizeSeasonalCommitmentCyclesForScore(List<SeasonalCommitmentCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCommitmentCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCapitalCallScore> deriveFallbackCapitalCallScoresFromCycle(List<SeasonalCommitmentCycle> items) {
        List<FallbackCapitalCallScore> out = new ArrayList<>();
        for (SeasonalCommitmentCycle item : items) {
            FallbackCapitalCallScore derived = FallbackCapitalCallScores.newFallbackCapitalCallScore(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceFallbackCapitalCallScore(FallbackCapitalCallScore item) {
        return LenientCommitmentCyclePolicies.classifyLenientCommitmentCycle(item.measuredValue());
    }
}
