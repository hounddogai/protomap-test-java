package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.leasing.lease.rule.DefaultLeaseRule;
import com.acme.finance.leasing.lease.rule.DefaultLeaseRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalScheduleFromRuleBridge {
    private RenewalScheduleFromRuleBridge() {}

    public static Map<String, Double> summarizeDefaultLeaseRulesForSchedule(List<DefaultLeaseRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultLeaseRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalSchedule> deriveRenewalSchedulesFromRule(List<DefaultLeaseRule> items) {
        List<RenewalSchedule> out = new ArrayList<>();
        for (DefaultLeaseRule item : items) {
            RenewalSchedule derived = RenewalSchedules.newRenewalSchedule(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignRenewalSchedule(RenewalSchedule item) {
        return DefaultLeaseRulePolicies.classifyDefaultLeaseRule(item.adjustedValue());
    }
}
