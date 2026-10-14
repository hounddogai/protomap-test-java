package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.cashmgmt.cashposition.positiontemplate.CashPositionRecord;
import com.acme.finance.cashmgmt.cashposition.positiontemplate.CashPositionRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityDraftFromRecordBridge {
    private LiquidityDraftFromRecordBridge() {}

    public static Map<String, Double> summarizeCashPositionRecordsForDraft(List<CashPositionRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityDraft> deriveLiquidityDraftsFromRecord(List<CashPositionRecord> items) {
        List<LiquidityDraft> out = new ArrayList<>();
        for (CashPositionRecord item : items) {
            LiquidityDraft derived = LiquidityDrafts.newLiquidityDraft(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleLiquidityDraft(LiquidityDraft item) {
        return CashPositionRecordPolicies.cashPositionRecordWeight(1, true);
    }
}
