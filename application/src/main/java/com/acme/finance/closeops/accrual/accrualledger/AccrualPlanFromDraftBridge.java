package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.closeops.consolidation.review.ConsolidationReviewPolicies;
import com.acme.finance.closeops.consolidation.review.PendingConsolidationDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualPlanFromDraftBridge {
    private AccrualPlanFromDraftBridge() {}

    public static Map<String, Double> summarizePendingConsolidationDraftsForPlan(List<PendingConsolidationDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingConsolidationDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualPlan> deriveAccrualPlansFromDraft(List<PendingConsolidationDraft> items) {
        List<AccrualPlan> out = new ArrayList<>();
        for (PendingConsolidationDraft item : items) {
            AccrualPlan derived = AccrualPlans.newAccrualPlan(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateAccrualPlan(AccrualPlan item) {
        return ConsolidationReviewPolicies.normalizeConsolidationReviewCode(item.getCode());
    }
}
