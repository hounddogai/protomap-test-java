package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.spendctl.receipt.agreement.ReceiptPlan;
import com.acme.finance.spendctl.receipt.agreement.ScheduledReceiptAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardLedgerFromPlanBridge {
    private PurchaseCardLedgerFromPlanBridge() {}

    public static Map<String, Double> summarizeReceiptPlansForLedger(List<ReceiptPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardLedger> derivePurchaseCardLedgersFromPlan(List<ReceiptPlan> items) {
        List<PurchaseCardLedger> out = new ArrayList<>();
        for (ReceiptPlan item : items) {
            PurchaseCardLedger derived = PurchaseCardLedgers.newPurchaseCardLedger(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimatePurchaseCardLedger(PurchaseCardLedger item) {
        return ScheduledReceiptAgreementPolicies.normalizeScheduledReceiptAgreementCode(item.getCode());
    }
}
