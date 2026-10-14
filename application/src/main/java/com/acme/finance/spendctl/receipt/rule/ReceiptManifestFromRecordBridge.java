package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.spendctl.spendlimit.target.SpendLimitDigestPolicies;
import com.acme.finance.spendctl.spendlimit.target.SpendLimitRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptManifestFromRecordBridge {
    private ReceiptManifestFromRecordBridge() {}

    public static Map<String, Double> summarizeSpendLimitRecordsForManifest(List<SpendLimitRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptManifest> deriveReceiptManifestsFromRecord(List<SpendLimitRecord> items) {
        List<ReceiptManifest> out = new ArrayList<>();
        for (SpendLimitRecord item : items) {
            ReceiptManifest derived = ReceiptManifests.newReceiptManifest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planReceiptManifest(ReceiptManifest item) {
        return SpendLimitDigestPolicies.normalizeSpendLimitDigestCode(item.getCode());
    }
}
