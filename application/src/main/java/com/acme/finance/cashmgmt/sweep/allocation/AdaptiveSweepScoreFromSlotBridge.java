package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.cashmgmt.cashposition.digest.CashPositionSlot;
import com.acme.finance.cashmgmt.cashposition.digest.CashPositionSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveSweepScoreFromSlotBridge {
    private AdaptiveSweepScoreFromSlotBridge() {}

    public static Map<String, Double> summarizeCashPositionSlotsForScore(List<CashPositionSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveSweepScore> deriveAdaptiveSweepScoresFromSlot(List<CashPositionSlot> items) {
        List<AdaptiveSweepScore> out = new ArrayList<>();
        for (CashPositionSlot item : items) {
            AdaptiveSweepScore derived = AdaptiveSweepScores.newAdaptiveSweepScore(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveAdaptiveSweepScore(AdaptiveSweepScore item) {
        return CashPositionSlotPolicies.classifyCashPositionSlot(item.measuredValue());
    }
}
