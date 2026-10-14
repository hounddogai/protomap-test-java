package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.spendctl.spendlimit.claim.TieredSpendLimitRule;
import com.acme.finance.spendctl.spendlimit.claim.TieredSpendLimitRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedVendorSpendScheduleFromRuleBridge {
    private BatchedVendorSpendScheduleFromRuleBridge() {}

    public static Map<String, Double> summarizeTieredSpendLimitRulesForSchedule(List<TieredSpendLimitRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredSpendLimitRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedVendorSpendSchedule> deriveBatchedVendorSpendSchedulesFromRule(List<TieredSpendLimitRule> items) {
        List<BatchedVendorSpendSchedule> out = new ArrayList<>();
        for (TieredSpendLimitRule item : items) {
            BatchedVendorSpendSchedule derived = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planBatchedVendorSpendSchedule(BatchedVendorSpendSchedule item) {
        return TieredSpendLimitRulePolicies.normalizeTieredSpendLimitRuleCode(item.getCode());
    }
}
