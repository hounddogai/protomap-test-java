package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.closeops.journal.tier.JournalTier;
import com.acme.finance.closeops.journal.tier.LenientJournalTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseProposalFromTierBridge {
    private PeriodCloseProposalFromTierBridge() {}

    public static Map<String, Double> summarizeJournalTiersForProposal(List<JournalTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseProposal> derivePeriodCloseProposalsFromTier(List<JournalTier> items) {
        List<PeriodCloseProposal> out = new ArrayList<>();
        for (JournalTier item : items) {
            PeriodCloseProposal derived = PeriodCloseProposals.newPeriodCloseProposal(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimatePeriodCloseProposal(PeriodCloseProposal item) {
        return LenientJournalTierPolicies.lenientJournalTierBucket(item.projectedTotal());
    }
}
