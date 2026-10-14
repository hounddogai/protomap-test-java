package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.spendctl.spendlimit.milestone.CappedSpendLimitReview;
import com.acme.finance.spendctl.spendlimit.milestone.GlobalSpendLimitDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitLedgerFromReviewBridge {
    private SpendLimitLedgerFromReviewBridge() {}

    public static Map<String, Double> summarizeCappedSpendLimitReviewsForLedger(List<CappedSpendLimitReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedSpendLimitReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitLedger> deriveSpendLimitLedgersFromReview(List<CappedSpendLimitReview> items) {
        List<SpendLimitLedger> out = new ArrayList<>();
        for (CappedSpendLimitReview item : items) {
            SpendLimitLedger derived = SpendLimitLedgers.newSpendLimitLedger(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applySpendLimitLedger(SpendLimitLedger item) {
        return GlobalSpendLimitDigestPolicies.globalSpendLimitDigestBucket(item.adjustedLoad());
    }
}
