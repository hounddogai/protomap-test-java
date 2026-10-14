package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.spendctl.vendorspend.spendvariance.DefaultVendorSpendPlanPolicies;
import com.acme.finance.spendctl.vendorspend.spendvariance.VendorSpendRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardEntryFromRuleBridge {
    private PurchaseCardEntryFromRuleBridge() {}

    public static Map<String, Double> summarizeVendorSpendRulesForEntry(List<VendorSpendRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardEntry> derivePurchaseCardEntriesFromRule(List<VendorSpendRule> items) {
        List<PurchaseCardEntry> out = new ArrayList<>();
        for (VendorSpendRule item : items) {
            PurchaseCardEntry derived = PurchaseCardEntries.newPurchaseCardEntry(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyPurchaseCardEntry(PurchaseCardEntry item) {
        return DefaultVendorSpendPlanPolicies.defaultVendorSpendPlanBucket(item.weightedVolume());
    }
}
