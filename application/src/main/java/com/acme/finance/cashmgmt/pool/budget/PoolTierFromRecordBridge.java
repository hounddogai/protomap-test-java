package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.cashmgmt.cashposition.positiontemplate.CashPositionRecord;
import com.acme.finance.cashmgmt.cashposition.positiontemplate.CashPositionSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolTierFromRecordBridge {
    private PoolTierFromRecordBridge() {}

    public static Map<String, Double> summarizeCashPositionRecordsForTier(List<CashPositionRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PoolTier> derivePoolTiersFromRecord(List<CashPositionRecord> items) {
        List<PoolTier> out = new ArrayList<>();
        for (CashPositionRecord item : items) {
            PoolTier derived = PoolTiers.newPoolTier(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settlePoolTier(PoolTier item) {
        return CashPositionSegmentPolicies.cashPositionSegmentWeight(5, true);
    }
}
