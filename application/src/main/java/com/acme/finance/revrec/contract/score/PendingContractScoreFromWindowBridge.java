package com.acme.finance.revrec.contract.score;

import com.acme.finance.revrec.standaloneprice.pricewindow.SeasonalStandalonePriceWindow;
import com.acme.finance.revrec.standaloneprice.pricewindow.StrictStandalonePriceVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingContractScoreFromWindowBridge {
    private PendingContractScoreFromWindowBridge() {}

    public static Map<String, Double> summarizeSeasonalStandalonePriceWindowsForScore(List<SeasonalStandalonePriceWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalStandalonePriceWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingContractScore> derivePendingContractScoresFromWindow(List<SeasonalStandalonePriceWindow> items) {
        List<PendingContractScore> out = new ArrayList<>();
        for (SeasonalStandalonePriceWindow item : items) {
            PendingContractScore derived = PendingContractScores.newPendingContractScore(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double applyPendingContractScore(PendingContractScore item) {
        return StrictStandalonePriceVariancePolicies.strictStandalonePriceVarianceWeight(4, true);
    }
}
