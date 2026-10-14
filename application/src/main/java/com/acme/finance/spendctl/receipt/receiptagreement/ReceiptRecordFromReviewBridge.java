package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.spendctl.vendorspend.review.VendorSpendReview;
import com.acme.finance.spendctl.vendorspend.review.VendorSpendReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptRecordFromReviewBridge {
    private ReceiptRecordFromReviewBridge() {}

    public static Map<String, Double> summarizeVendorSpendReviewsForRecord(List<VendorSpendReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptRecord> deriveReceiptRecordsFromReview(List<VendorSpendReview> items) {
        List<ReceiptRecord> out = new ArrayList<>();
        for (VendorSpendReview item : items) {
            ReceiptRecord derived = ReceiptRecords.newReceiptRecord(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveReceiptRecord(ReceiptRecord item) {
        return VendorSpendReviewPolicies.normalizeVendorSpendReviewCode(item.getCode());
    }
}
