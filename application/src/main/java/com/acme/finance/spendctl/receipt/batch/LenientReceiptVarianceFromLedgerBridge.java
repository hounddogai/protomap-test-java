package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.spendctl.spendlimit.proposal.SpendLimitLedger;
import com.acme.finance.spendctl.spendlimit.proposal.SpendLimitLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientReceiptVarianceFromLedgerBridge {
    private LenientReceiptVarianceFromLedgerBridge() {}

    public static Map<String, Double> summarizeSpendLimitLedgersForVariance(List<SpendLimitLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientReceiptVariance> deriveLenientReceiptVariancesFromLedger(List<SpendLimitLedger> items) {
        List<LenientReceiptVariance> out = new ArrayList<>();
        for (SpendLimitLedger item : items) {
            LenientReceiptVariance derived = LenientReceiptVariances.newLenientReceiptVariance(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeLenientReceiptVariance(LenientReceiptVariance item) {
        return SpendLimitLedgerPolicies.spendLimitLedgerBucket(item.measuredValue());
    }
}
