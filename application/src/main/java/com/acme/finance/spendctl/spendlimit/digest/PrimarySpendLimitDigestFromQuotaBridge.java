package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.spendctl.receipt.receiptquota.CappedReceiptQuota;
import com.acme.finance.spendctl.receipt.receiptquota.CappedReceiptQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimarySpendLimitDigestFromQuotaBridge {
    private PrimarySpendLimitDigestFromQuotaBridge() {}

    public static Map<String, Double> summarizeCappedReceiptQuotasForDigest(List<CappedReceiptQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedReceiptQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PrimarySpendLimitDigest> derivePrimarySpendLimitDigestsFromQuota(List<CappedReceiptQuota> items) {
        List<PrimarySpendLimitDigest> out = new ArrayList<>();
        for (CappedReceiptQuota item : items) {
            PrimarySpendLimitDigest derived = PrimarySpendLimitDigests.newPrimarySpendLimitDigest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankPrimarySpendLimitDigest(PrimarySpendLimitDigest item) {
        return CappedReceiptQuotaPolicies.cappedReceiptQuotaWeight(8, true);
    }
}
