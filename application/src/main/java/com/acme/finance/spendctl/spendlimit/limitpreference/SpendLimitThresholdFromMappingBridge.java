package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.spendctl.purchasecard.schedule.PurchaseCardMapping;
import com.acme.finance.spendctl.purchasecard.schedule.PurchaseCardRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitThresholdFromMappingBridge {
    private SpendLimitThresholdFromMappingBridge() {}

    public static Map<String, Double> summarizePurchaseCardMappingsForThreshold(List<PurchaseCardMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitThreshold> deriveSpendLimitThresholdsFromMapping(List<PurchaseCardMapping> items) {
        List<SpendLimitThreshold> out = new ArrayList<>();
        for (PurchaseCardMapping item : items) {
            SpendLimitThreshold derived = SpendLimitThresholds.newSpendLimitThreshold(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchSpendLimitThreshold(SpendLimitThreshold item) {
        return PurchaseCardRulePolicies.normalizePurchaseCardRuleCode(item.getCode());
    }
}
