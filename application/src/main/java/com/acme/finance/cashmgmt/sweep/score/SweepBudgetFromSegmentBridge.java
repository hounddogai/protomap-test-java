package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.cashmgmt.cashposition.segment.CashPositionBaselinePolicies;
import com.acme.finance.cashmgmt.cashposition.segment.WeightedCashPositionSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepBudgetFromSegmentBridge {
    private SweepBudgetFromSegmentBridge() {}

    public static Map<String, Double> summarizeWeightedCashPositionSegmentsForBudget(List<WeightedCashPositionSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedCashPositionSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SweepBudget> deriveSweepBudgetsFromSegment(List<WeightedCashPositionSegment> items) {
        List<SweepBudget> out = new ArrayList<>();
        for (WeightedCashPositionSegment item : items) {
            SweepBudget derived = SweepBudgets.newSweepBudget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchSweepBudget(SweepBudget item) {
        return CashPositionBaselinePolicies.normalizeCashPositionBaselineCode(item.getCode());
    }
}
