package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.spendctl.receipt.plan.GlobalReceiptReservationPolicies;
import com.acme.finance.spendctl.receipt.plan.SeasonalReceiptPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardAgreementFromPlanBridge {
    private PurchaseCardAgreementFromPlanBridge() {}

    public static Map<String, Double> summarizeSeasonalReceiptPlansForAgreement(List<SeasonalReceiptPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalReceiptPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardAgreement> derivePurchaseCardAgreementsFromPlan(List<SeasonalReceiptPlan> items) {
        List<PurchaseCardAgreement> out = new ArrayList<>();
        for (SeasonalReceiptPlan item : items) {
            PurchaseCardAgreement derived = PurchaseCardAgreements.newPurchaseCardAgreement(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizePurchaseCardAgreement(PurchaseCardAgreement item) {
        return GlobalReceiptReservationPolicies.globalReceiptReservationBucket(item.projectedVolume());
    }
}
