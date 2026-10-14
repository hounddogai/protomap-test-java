package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.spendctl.receipt.receiptagreement.ManualReceiptAgreement;
import com.acme.finance.spendctl.receipt.receiptagreement.ManualReceiptAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendPolicyFromAgreementBridge {
    private VendorSpendPolicyFromAgreementBridge() {}

    public static Map<String, Double> summarizeManualReceiptAgreementsForPolicy(List<ManualReceiptAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualReceiptAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendPolicy> deriveVendorSpendPoliciesFromAgreement(List<ManualReceiptAgreement> items) {
        List<VendorSpendPolicy> out = new ArrayList<>();
        for (ManualReceiptAgreement item : items) {
            VendorSpendPolicy derived = VendorSpendPolicies.newVendorSpendPolicy(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignVendorSpendPolicy(VendorSpendPolicy item) {
        return ManualReceiptAgreementPolicies.normalizeManualReceiptAgreementCode(item.getCode());
    }
}
