package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.leasing.amortization.amortizationsummary.WeightedAmortizationOverride;
import com.acme.finance.leasing.amortization.amortizationsummary.WeightedAmortizationOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredPaymentScheduleRollupFromOverrideBridge {
    private TieredPaymentScheduleRollupFromOverrideBridge() {}

    public static Map<String, Double> summarizeWeightedAmortizationOverridesForRollup(List<WeightedAmortizationOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedAmortizationOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredPaymentScheduleRollup> deriveTieredPaymentScheduleRollupsFromOverride(List<WeightedAmortizationOverride> items) {
        List<TieredPaymentScheduleRollup> out = new ArrayList<>();
        for (WeightedAmortizationOverride item : items) {
            TieredPaymentScheduleRollup derived = TieredPaymentScheduleRollups.newTieredPaymentScheduleRollup(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTieredPaymentScheduleRollup(TieredPaymentScheduleRollup item) {
        return WeightedAmortizationOverridePolicies.normalizeWeightedAmortizationOverrideCode(item.getCode());
    }
}
