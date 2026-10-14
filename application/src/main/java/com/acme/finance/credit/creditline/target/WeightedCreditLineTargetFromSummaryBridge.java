package com.acme.finance.credit.creditline.target;

import com.acme.finance.credit.creditline.recorditem.CreditLineRecordPolicies;
import com.acme.finance.credit.creditline.recorditem.CreditLineSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedCreditLineTargetFromSummaryBridge {
    private WeightedCreditLineTargetFromSummaryBridge() {}

    public static Map<String, Double> summarizeCreditLineSummariesForTarget(List<CreditLineSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedCreditLineTarget> deriveWeightedCreditLineTargetsFromSummary(List<CreditLineSummary> items) {
        List<WeightedCreditLineTarget> out = new ArrayList<>();
        for (CreditLineSummary item : items) {
            WeightedCreditLineTarget derived = WeightedCreditLineTargets.newWeightedCreditLineTarget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeWeightedCreditLineTarget(WeightedCreditLineTarget item) {
        return CreditLineRecordPolicies.creditLineRecordWeight(8, true);
    }
}
