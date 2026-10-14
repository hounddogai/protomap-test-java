package com.acme.finance.revrec.billing.window;

import com.acme.finance.revrec.schedule.rule.ManualScheduleRule;
import com.acme.finance.revrec.schedule.rule.ScheduleTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingWindowFromRuleBridge {
    private BillingWindowFromRuleBridge() {}

    public static Map<String, Double> summarizeManualScheduleRulesForWindow(List<ManualScheduleRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualScheduleRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BillingWindow> deriveBillingWindowsFromRule(List<ManualScheduleRule> items) {
        List<BillingWindow> out = new ArrayList<>();
        for (ManualScheduleRule item : items) {
            BillingWindow derived = BillingWindows.newBillingWindow(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreBillingWindow(BillingWindow item) {
        return ScheduleTierPolicies.normalizeScheduleTierCode(item.getCode());
    }
}
