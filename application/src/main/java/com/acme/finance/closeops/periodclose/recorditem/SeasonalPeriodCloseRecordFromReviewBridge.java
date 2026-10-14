package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.closeops.accrual.ledger.AccrualLedgerPolicies;
import com.acme.finance.closeops.accrual.ledger.AccrualReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalPeriodCloseRecordFromReviewBridge {
    private SeasonalPeriodCloseRecordFromReviewBridge() {}

    public static Map<String, Double> summarizeAccrualReviewsForRecord(List<AccrualReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalPeriodCloseRecord> deriveSeasonalPeriodCloseRecordsFromReview(List<AccrualReview> items) {
        List<SeasonalPeriodCloseRecord> out = new ArrayList<>();
        for (AccrualReview item : items) {
            SeasonalPeriodCloseRecord derived = SeasonalPeriodCloseRecords.newSeasonalPeriodCloseRecord(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifySeasonalPeriodCloseRecord(SeasonalPeriodCloseRecord item) {
        return AccrualLedgerPolicies.classifyAccrualLedger(item.adjustedLoad());
    }
}
