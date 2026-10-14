package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.revrec.performanceobligation.adjustment.PerformanceObligationAuditPolicies;
import com.acme.finance.revrec.performanceobligation.adjustment.PerformanceObligationTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualStandalonePriceRuleFromTargetBridge {
    private ManualStandalonePriceRuleFromTargetBridge() {}

    public static Map<String, Double> summarizePerformanceObligationTargetsForRule(List<PerformanceObligationTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualStandalonePriceRule> deriveManualStandalonePriceRulesFromTarget(List<PerformanceObligationTarget> items) {
        List<ManualStandalonePriceRule> out = new ArrayList<>();
        for (PerformanceObligationTarget item : items) {
            ManualStandalonePriceRule derived = ManualStandalonePriceRules.newManualStandalonePriceRule(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planManualStandalonePriceRule(ManualStandalonePriceRule item) {
        return PerformanceObligationAuditPolicies.performanceObligationAuditBucket(item.measuredValue());
    }
}
