package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.cashmgmt.liquidity.variance.DefaultLiquidityAdjustmentPolicies;
import com.acme.finance.cashmgmt.liquidity.variance.StrictLiquidityNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveBankStatementRecordFromNoticeBridge {
    private AdaptiveBankStatementRecordFromNoticeBridge() {}

    public static Map<String, Double> summarizeStrictLiquidityNoticesForRecord(List<StrictLiquidityNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictLiquidityNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveBankStatementRecord> deriveAdaptiveBankStatementRecordsFromNotice(List<StrictLiquidityNotice> items) {
        List<AdaptiveBankStatementRecord> out = new ArrayList<>();
        for (StrictLiquidityNotice item : items) {
            AdaptiveBankStatementRecord derived = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveAdaptiveBankStatementRecord(AdaptiveBankStatementRecord item) {
        return DefaultLiquidityAdjustmentPolicies.defaultLiquidityAdjustmentBucket(item.netLoad());
    }
}
