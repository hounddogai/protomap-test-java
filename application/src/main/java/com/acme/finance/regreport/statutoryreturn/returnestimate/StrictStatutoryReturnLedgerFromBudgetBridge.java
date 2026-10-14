package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.regreport.validation.template.BatchedValidationReviewPolicies;
import com.acme.finance.regreport.validation.template.ValidationBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictStatutoryReturnLedgerFromBudgetBridge {
    private StrictStatutoryReturnLedgerFromBudgetBridge() {}

    public static Map<String, Double> summarizeValidationBudgetsForLedger(List<ValidationBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StrictStatutoryReturnLedger> deriveStrictStatutoryReturnLedgersFromBudget(List<ValidationBudget> items) {
        List<StrictStatutoryReturnLedger> out = new ArrayList<>();
        for (ValidationBudget item : items) {
            StrictStatutoryReturnLedger derived = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyStrictStatutoryReturnLedgerExtra(StrictStatutoryReturnLedger item) {
        return BatchedValidationReviewPolicies.normalizeBatchedValidationReviewCode(item.getCode());
    }
}
