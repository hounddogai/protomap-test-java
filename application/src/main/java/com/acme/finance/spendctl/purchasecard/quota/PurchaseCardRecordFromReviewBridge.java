package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.spendctl.approvalchain.review.ApprovalChainReview;
import com.acme.finance.spendctl.approvalchain.review.ApprovalChainReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardRecordFromReviewBridge {
    private PurchaseCardRecordFromReviewBridge() {}

    public static Map<String, Double> summarizeApprovalChainReviewsForRecord(List<ApprovalChainReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardRecord> derivePurchaseCardRecordsFromReview(List<ApprovalChainReview> items) {
        List<PurchaseCardRecord> out = new ArrayList<>();
        for (ApprovalChainReview item : items) {
            PurchaseCardRecord derived = PurchaseCardRecords.newPurchaseCardRecord(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimatePurchaseCardRecord(PurchaseCardRecord item) {
        return ApprovalChainReviewPolicies.approvalChainReviewBucket(item.effectiveLoad());
    }
}
