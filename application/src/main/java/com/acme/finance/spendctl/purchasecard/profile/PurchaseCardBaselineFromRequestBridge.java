package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.spendctl.spendlimit.rule.DefaultSpendLimitForecastPolicies;
import com.acme.finance.spendctl.spendlimit.rule.GlobalSpendLimitRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardBaselineFromRequestBridge {
    private PurchaseCardBaselineFromRequestBridge() {}

    public static Map<String, Double> summarizeGlobalSpendLimitRequestsForBaseline(List<GlobalSpendLimitRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalSpendLimitRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardBaseline> derivePurchaseCardBaselinesFromRequest(List<GlobalSpendLimitRequest> items) {
        List<PurchaseCardBaseline> out = new ArrayList<>();
        for (GlobalSpendLimitRequest item : items) {
            PurchaseCardBaseline derived = PurchaseCardBaselines.newPurchaseCardBaseline(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchPurchaseCardBaseline(PurchaseCardBaseline item) {
        return DefaultSpendLimitForecastPolicies.classifyDefaultSpendLimitForecast(item.effectiveVolume());
    }
}
