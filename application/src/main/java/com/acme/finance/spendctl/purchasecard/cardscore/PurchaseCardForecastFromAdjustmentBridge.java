package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.spendctl.policybreach.adjustment.ManualPolicyBreachAdjustment;
import com.acme.finance.spendctl.policybreach.adjustment.PolicyBreachDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardForecastFromAdjustmentBridge {
    private PurchaseCardForecastFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeManualPolicyBreachAdjustmentsForForecast(List<ManualPolicyBreachAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPolicyBreachAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardForecast> derivePurchaseCardForecastsFromAdjustment(List<ManualPolicyBreachAdjustment> items) {
        List<PurchaseCardForecast> out = new ArrayList<>();
        for (ManualPolicyBreachAdjustment item : items) {
            PurchaseCardForecast derived = PurchaseCardForecasts.newPurchaseCardForecast(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitPurchaseCardForecast(PurchaseCardForecast item) {
        return PolicyBreachDigestPolicies.normalizePolicyBreachDigestCode(item.getCode());
    }
}
