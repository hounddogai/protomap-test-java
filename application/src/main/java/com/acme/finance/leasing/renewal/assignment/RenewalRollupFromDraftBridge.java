package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.leasing.amortization.draft.AmortizationDraft;
import com.acme.finance.leasing.amortization.draft.AmortizationDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalRollupFromDraftBridge {
    private RenewalRollupFromDraftBridge() {}

    public static Map<String, Double> summarizeAmortizationDraftsForRollup(List<AmortizationDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalRollup> deriveRenewalRollupsFromDraft(List<AmortizationDraft> items) {
        List<RenewalRollup> out = new ArrayList<>();
        for (AmortizationDraft item : items) {
            RenewalRollup derived = RenewalRollups.newRenewalRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveRenewalRollup(RenewalRollup item) {
        return AmortizationDraftPolicies.amortizationDraftWeight(3, true);
    }
}
