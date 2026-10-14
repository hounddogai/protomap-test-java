package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.closeops.periodclose.rollup.PeriodCloseRollupPolicies;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualAdjustmentFromTemplateBridge {
    private AccrualAdjustmentFromTemplateBridge() {}

    public static Map<String, Double> summarizePeriodCloseTemplatesForAdjustment(List<PeriodCloseTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualAdjustment> deriveAccrualAdjustmentsFromTemplate(List<PeriodCloseTemplate> items) {
        List<AccrualAdjustment> out = new ArrayList<>();
        for (PeriodCloseTemplate item : items) {
            AccrualAdjustment derived = AccrualAdjustments.newAccrualAdjustment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchAccrualAdjustment(AccrualAdjustment item) {
        return PeriodCloseRollupPolicies.periodCloseRollupBucket(item.adjustedValue());
    }
}
