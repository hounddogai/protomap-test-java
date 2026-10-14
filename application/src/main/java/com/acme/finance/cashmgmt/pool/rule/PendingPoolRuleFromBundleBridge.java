package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.cashmgmt.cashposition.segment.CashPositionBaselinePolicies;
import com.acme.finance.cashmgmt.cashposition.segment.ScheduledCashPositionBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingPoolRuleFromBundleBridge {
    private PendingPoolRuleFromBundleBridge() {}

    public static Map<String, Double> summarizeScheduledCashPositionBundlesForRule(List<ScheduledCashPositionBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledCashPositionBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingPoolRule> derivePendingPoolRulesFromBundle(List<ScheduledCashPositionBundle> items) {
        List<PendingPoolRule> out = new ArrayList<>();
        for (ScheduledCashPositionBundle item : items) {
            PendingPoolRule derived = PendingPoolRules.newPendingPoolRule(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scorePendingPoolRule(PendingPoolRule item) {
        return CashPositionBaselinePolicies.normalizeCashPositionBaselineCode(item.getCode());
    }
}
