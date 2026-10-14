package com.acme.finance.investor.fund.agreement;

import com.acme.finance.investor.capitalcall.milestone.FallbackCapitalCallScore;
import com.acme.finance.investor.capitalcall.milestone.GlobalCapitalCallSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredFundDigestFromScoreBridge {
    private TieredFundDigestFromScoreBridge() {}

    public static Map<String, Double> summarizeFallbackCapitalCallScoresForDigest(List<FallbackCapitalCallScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackCapitalCallScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredFundDigest> deriveTieredFundDigestsFromScore(List<FallbackCapitalCallScore> items) {
        List<TieredFundDigest> out = new ArrayList<>();
        for (FallbackCapitalCallScore item : items) {
            TieredFundDigest derived = TieredFundDigests.newTieredFundDigest(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectTieredFundDigest(TieredFundDigest item) {
        return GlobalCapitalCallSlotPolicies.normalizeGlobalCapitalCallSlotCode(item.getCode());
    }
}
