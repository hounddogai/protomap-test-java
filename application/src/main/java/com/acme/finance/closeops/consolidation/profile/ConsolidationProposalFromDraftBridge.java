package com.acme.finance.closeops.consolidation.profile;

import com.acme.finance.closeops.consolidation.consolidationrule.ConsolidationDraft;
import com.acme.finance.closeops.consolidation.consolidationrule.StrictConsolidationRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationProposalFromDraftBridge {
    private ConsolidationProposalFromDraftBridge() {}

    public static Map<String, Double> summarizeConsolidationDraftsForProposal(List<ConsolidationDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationProposal> deriveConsolidationProposalsFromDraft(List<ConsolidationDraft> items) {
        List<ConsolidationProposal> out = new ArrayList<>();
        for (ConsolidationDraft item : items) {
            ConsolidationProposal derived = ConsolidationProposals.newConsolidationProposal(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleConsolidationProposal(ConsolidationProposal item) {
        return StrictConsolidationRulePolicies.strictConsolidationRuleWeight(9, true);
    }
}
