package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.cashmgmt.forecast.template.ForecastOverride;
import com.acme.finance.cashmgmt.forecast.template.ScheduledForecastGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementBaselineFromOverrideBridge {
    private BankStatementBaselineFromOverrideBridge() {}

    public static Map<String, Double> summarizeForecastOverridesForBaseline(List<ForecastOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementBaseline> deriveBankStatementBaselinesFromOverride(List<ForecastOverride> items) {
        List<BankStatementBaseline> out = new ArrayList<>();
        for (ForecastOverride item : items) {
            BankStatementBaseline derived = BankStatementBaselines.newBankStatementBaseline(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchBankStatementBaseline(BankStatementBaseline item) {
        return ScheduledForecastGroupPolicies.scheduledForecastGroupBucket(item.projectedTotal());
    }
}
