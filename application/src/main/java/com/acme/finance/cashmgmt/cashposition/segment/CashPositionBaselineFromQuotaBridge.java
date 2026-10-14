package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.cashmgmt.liquidity.quota.LiquidityQuota;
import com.acme.finance.cashmgmt.liquidity.quota.TieredLiquidityScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionBaselineFromQuotaBridge {
    private CashPositionBaselineFromQuotaBridge() {}

    public static Map<String, Double> summarizeLiquidityQuotasForBaseline(List<LiquidityQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionBaseline> deriveCashPositionBaselinesFromQuota(List<LiquidityQuota> items) {
        List<CashPositionBaseline> out = new ArrayList<>();
        for (LiquidityQuota item : items) {
            CashPositionBaseline derived = CashPositionBaselines.newCashPositionBaseline(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitCashPositionBaseline(CashPositionBaseline item) {
        return TieredLiquidityScorePolicies.tieredLiquidityScoreBucket(item.weightedVolume());
    }
}
