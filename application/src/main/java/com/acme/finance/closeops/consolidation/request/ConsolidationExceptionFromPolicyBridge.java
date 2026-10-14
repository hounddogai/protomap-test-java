package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.closeops.journal.journalpolicy.JournalTemplatePolicies;
import com.acme.finance.closeops.journal.journalpolicy.WeightedJournalPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationExceptionFromPolicyBridge {
    private ConsolidationExceptionFromPolicyBridge() {}

    public static Map<String, Double> summarizeWeightedJournalPoliciesForException(List<WeightedJournalPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedJournalPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationException> deriveConsolidationExceptionsFromPolicy(List<WeightedJournalPolicy> items) {
        List<ConsolidationException> out = new ArrayList<>();
        for (WeightedJournalPolicy item : items) {
            ConsolidationException derived = ConsolidationExceptions.newConsolidationException(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeConsolidationException(ConsolidationException item) {
        return JournalTemplatePolicies.journalTemplateWeight(5, true);
    }
}
