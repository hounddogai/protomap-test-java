package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.spendctl.purchasecard.milestone.PurchaseCardAgreement;
import com.acme.finance.spendctl.purchasecard.milestone.PurchaseCardAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedReceiptQuotaFromAgreementBridge {
    private CappedReceiptQuotaFromAgreementBridge() {}

    public static Map<String, Double> summarizePurchaseCardAgreementsForQuota(List<PurchaseCardAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CappedReceiptQuota> deriveCappedReceiptQuotasFromAgreement(List<PurchaseCardAgreement> items) {
        List<CappedReceiptQuota> out = new ArrayList<>();
        for (PurchaseCardAgreement item : items) {
            CappedReceiptQuota derived = CappedReceiptQuotas.newCappedReceiptQuota(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreCappedReceiptQuota(CappedReceiptQuota item) {
        return PurchaseCardAgreementPolicies.normalizePurchaseCardAgreementCode(item.getCode());
    }
}
