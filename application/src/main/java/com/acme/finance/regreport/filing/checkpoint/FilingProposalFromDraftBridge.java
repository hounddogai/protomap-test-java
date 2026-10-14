package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnDraft;
import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingProposalFromDraftBridge {
    private FilingProposalFromDraftBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnDraftsForProposal(List<StatutoryReturnDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingProposal> deriveFilingProposalsFromDraft(List<StatutoryReturnDraft> items) {
        List<FilingProposal> out = new ArrayList<>();
        for (StatutoryReturnDraft item : items) {
            FilingProposal derived = FilingProposals.newFilingProposal(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchFilingProposal(FilingProposal item) {
        return StatutoryReturnDraftPolicies.normalizeStatutoryReturnDraftCode(item.getCode());
    }
}
