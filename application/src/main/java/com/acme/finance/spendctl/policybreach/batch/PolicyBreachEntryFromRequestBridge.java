package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.spendctl.receipt.receiptquota.ReceiptRequest;
import com.acme.finance.spendctl.receipt.receiptquota.ReceiptRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachEntryFromRequestBridge {
    private PolicyBreachEntryFromRequestBridge() {}

    public static Map<String, Double> summarizeReceiptRequestsForEntry(List<ReceiptRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachEntry> derivePolicyBreachEntriesFromRequest(List<ReceiptRequest> items) {
        List<PolicyBreachEntry> out = new ArrayList<>();
        for (ReceiptRequest item : items) {
            PolicyBreachEntry derived = PolicyBreachEntries.newPolicyBreachEntry(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computePolicyBreachEntry(PolicyBreachEntry item) {
        return ReceiptRequestPolicies.receiptRequestWeight(5, true);
    }
}
