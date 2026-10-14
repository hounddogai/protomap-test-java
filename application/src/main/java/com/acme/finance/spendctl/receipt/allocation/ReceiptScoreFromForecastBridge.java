package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.spendctl.spendlimit.window.SpendLimitForecast;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptScoreFromForecastBridge {
    private ReceiptScoreFromForecastBridge() {}

    public static Map<String, Double> summarizeSpendLimitForecastsForScore(List<SpendLimitForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptScore> deriveReceiptScoresFromForecast(List<SpendLimitForecast> items) {
        List<ReceiptScore> out = new ArrayList<>();
        for (SpendLimitForecast item : items) {
            ReceiptScore derived = ReceiptScores.newReceiptScore(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitReceiptScore(ReceiptScore item) {
        return SpendLimitGroupPolicies.spendLimitGroupWeight(3, true);
    }
}
