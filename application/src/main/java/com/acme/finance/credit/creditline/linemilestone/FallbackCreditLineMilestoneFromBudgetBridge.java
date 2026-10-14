package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.credit.exposure.bundle.CappedExposureBudget;
import com.acme.finance.credit.exposure.bundle.CappedExposureBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCreditLineMilestoneFromBudgetBridge {
    private FallbackCreditLineMilestoneFromBudgetBridge() {}

    public static Map<String, Double> summarizeCappedExposureBudgetsForMilestone(List<CappedExposureBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedExposureBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCreditLineMilestone> deriveFallbackCreditLineMilestonesFromBudget(List<CappedExposureBudget> items) {
        List<FallbackCreditLineMilestone> out = new ArrayList<>();
        for (CappedExposureBudget item : items) {
            FallbackCreditLineMilestone derived = FallbackCreditLineMilestones.newFallbackCreditLineMilestone(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planFallbackCreditLineMilestone(FallbackCreditLineMilestone item) {
        return CappedExposureBudgetPolicies.normalizeCappedExposureBudgetCode(item.getCode());
    }
}
