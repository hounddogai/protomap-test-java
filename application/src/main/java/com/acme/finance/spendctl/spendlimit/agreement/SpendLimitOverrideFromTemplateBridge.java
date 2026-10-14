package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.spendctl.purchasecard.cardquota.GlobalPurchaseCardQuotaPolicies;
import com.acme.finance.spendctl.purchasecard.cardquota.PurchaseCardTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitOverrideFromTemplateBridge {
    private SpendLimitOverrideFromTemplateBridge() {}

    public static Map<String, Double> summarizePurchaseCardTemplatesForOverride(List<PurchaseCardTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitOverride> deriveSpendLimitOverridesFromTemplate(List<PurchaseCardTemplate> items) {
        List<SpendLimitOverride> out = new ArrayList<>();
        for (PurchaseCardTemplate item : items) {
            SpendLimitOverride derived = SpendLimitOverrides.newSpendLimitOverride(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankSpendLimitOverride(SpendLimitOverride item) {
        return GlobalPurchaseCardQuotaPolicies.classifyGlobalPurchaseCardQuota(item.projectedVolume());
    }
}
