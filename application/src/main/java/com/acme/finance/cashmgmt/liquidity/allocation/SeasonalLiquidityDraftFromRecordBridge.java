package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.cashmgmt.bankstatement.milestone.AdaptiveBankStatementRecord;
import com.acme.finance.cashmgmt.bankstatement.milestone.BankStatementMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalLiquidityDraftFromRecordBridge {
    private SeasonalLiquidityDraftFromRecordBridge() {}

    public static Map<String, Double> summarizeAdaptiveBankStatementRecordsForDraft(List<AdaptiveBankStatementRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveBankStatementRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalLiquidityDraft> deriveSeasonalLiquidityDraftsFromRecord(List<AdaptiveBankStatementRecord> items) {
        List<SeasonalLiquidityDraft> out = new ArrayList<>();
        for (AdaptiveBankStatementRecord item : items) {
            SeasonalLiquidityDraft derived = SeasonalLiquidityDrafts.newSeasonalLiquidityDraft(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchSeasonalLiquidityDraft(SeasonalLiquidityDraft item) {
        return BankStatementMilestonePolicies.classifyBankStatementMilestone(item.weightedVolume());
    }
}
