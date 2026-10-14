package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.credit.rating.draft.LenientRatingForecastPolicies;
import com.acme.finance.credit.rating.draft.StrictRatingDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantBudgetFromDraftBridge {
    private CovenantBudgetFromDraftBridge() {}

    public static Map<String, Double> summarizeStrictRatingDraftsForBudget(List<StrictRatingDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictRatingDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantBudget> deriveCovenantBudgetsFromDraft(List<StrictRatingDraft> items) {
        List<CovenantBudget> out = new ArrayList<>();
        for (StrictRatingDraft item : items) {
            CovenantBudget derived = CovenantBudgets.newCovenantBudget(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreCovenantBudget(CovenantBudget item) {
        return LenientRatingForecastPolicies.normalizeLenientRatingForecastCode(item.getCode());
    }
}
