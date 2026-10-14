package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.closeops.elimination.quota.EliminationProposalPolicies;
import com.acme.finance.closeops.elimination.quota.EliminationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalSummaryFromRuleBridge {
    private JournalSummaryFromRuleBridge() {}

    public static Map<String, Double> summarizeEliminationRulesForSummary(List<EliminationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<JournalSummary> deriveJournalSummariesFromRule(List<EliminationRule> items) {
        List<JournalSummary> out = new ArrayList<>();
        for (EliminationRule item : items) {
            JournalSummary derived = JournalSummaries.newJournalSummary(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankJournalSummary(JournalSummary item) {
        return EliminationProposalPolicies.eliminationProposalBucket(item.netLoad());
    }
}
