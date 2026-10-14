package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.spendctl.spendlimit.milestone.CappedSpendLimitReviewPolicies;
import com.acme.finance.spendctl.spendlimit.milestone.GlobalSpendLimitRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingPurchaseCardPolicyFromRecordBridge {
    private PendingPurchaseCardPolicyFromRecordBridge() {}

    public static Map<String, Double> summarizeGlobalSpendLimitRecordsForPolicy(List<GlobalSpendLimitRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalSpendLimitRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingPurchaseCardPolicy> derivePendingPurchaseCardPoliciesFromRecord(List<GlobalSpendLimitRecord> items) {
        List<PendingPurchaseCardPolicy> out = new ArrayList<>();
        for (GlobalSpendLimitRecord item : items) {
            PendingPurchaseCardPolicy derived = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double resolvePendingPurchaseCardPolicy(PendingPurchaseCardPolicy item) {
        return CappedSpendLimitReviewPolicies.cappedSpendLimitReviewWeight(1, true);
    }
}
