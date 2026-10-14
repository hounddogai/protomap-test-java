package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.spendctl.spendlimit.bundle.DefaultSpendLimitClaimPolicies;
import com.acme.finance.spendctl.spendlimit.bundle.FallbackSpendLimitBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedReceiptQuotaFromBundleBridge {
    private CappedReceiptQuotaFromBundleBridge() {}

    public static Map<String, Double> summarizeFallbackSpendLimitBundlesForQuota(List<FallbackSpendLimitBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackSpendLimitBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedReceiptQuota> deriveCappedReceiptQuotasFromBundle(List<FallbackSpendLimitBundle> items) {
        List<CappedReceiptQuota> out = new ArrayList<>();
        for (FallbackSpendLimitBundle item : items) {
            CappedReceiptQuota derived = CappedReceiptQuotas.newCappedReceiptQuota(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectCappedReceiptQuota(CappedReceiptQuota item) {
        return DefaultSpendLimitClaimPolicies.classifyDefaultSpendLimitClaim(item.adjustedLoad());
    }
}
