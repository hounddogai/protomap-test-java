package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.taxops.withholding.milestone.RegionalWithholdingRulePolicies;
import com.acme.finance.taxops.withholding.milestone.WeightedWithholdingAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingPlanFromAgreementBridge {
    private WithholdingPlanFromAgreementBridge() {}

    public static Map<String, Double> summarizeWeightedWithholdingAgreementsForPlan(List<WeightedWithholdingAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedWithholdingAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingPlan> deriveWithholdingPlansFromAgreement(List<WeightedWithholdingAgreement> items) {
        List<WithholdingPlan> out = new ArrayList<>();
        for (WeightedWithholdingAgreement item : items) {
            WithholdingPlan derived = WithholdingPlans.newWithholdingPlan(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileWithholdingPlan(WithholdingPlan item) {
        return RegionalWithholdingRulePolicies.regionalWithholdingRuleWeight(1, true);
    }
}
