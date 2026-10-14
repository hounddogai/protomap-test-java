package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.spendctl.vendorspend.review.RegionalVendorSpendLedger;
import com.acme.finance.spendctl.vendorspend.review.VendorSpendReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPurchaseCardTemplateFromLedgerBridge {
    private ManualPurchaseCardTemplateFromLedgerBridge() {}

    public static Map<String, Double> summarizeRegionalVendorSpendLedgersForTemplate(List<RegionalVendorSpendLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalVendorSpendLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPurchaseCardTemplate> deriveManualPurchaseCardTemplatesFromLedger(List<RegionalVendorSpendLedger> items) {
        List<ManualPurchaseCardTemplate> out = new ArrayList<>();
        for (RegionalVendorSpendLedger item : items) {
            ManualPurchaseCardTemplate derived = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeManualPurchaseCardTemplate(ManualPurchaseCardTemplate item) {
        return VendorSpendReviewPolicies.normalizeVendorSpendReviewCode(item.getCode());
    }
}
