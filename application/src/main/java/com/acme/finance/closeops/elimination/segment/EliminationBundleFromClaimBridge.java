package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.closeops.journal.journalpolicy.JournalTemplatePolicies;
import com.acme.finance.closeops.journal.journalpolicy.PendingJournalClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationBundleFromClaimBridge {
    private EliminationBundleFromClaimBridge() {}

    public static Map<String, Double> summarizePendingJournalClaimsForBundle(List<PendingJournalClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingJournalClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationBundle> deriveEliminationBundlesFromClaim(List<PendingJournalClaim> items) {
        List<EliminationBundle> out = new ArrayList<>();
        for (PendingJournalClaim item : items) {
            EliminationBundle derived = EliminationBundles.newEliminationBundle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleEliminationBundle(EliminationBundle item) {
        return JournalTemplatePolicies.journalTemplateWeight(8, true);
    }
}
