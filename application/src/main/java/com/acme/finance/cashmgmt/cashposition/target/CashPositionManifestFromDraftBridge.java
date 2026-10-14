package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.cashmgmt.bankstatement.claim.CappedBankStatementDraft;
import com.acme.finance.cashmgmt.bankstatement.claim.CappedBankStatementDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionManifestFromDraftBridge {
    private CashPositionManifestFromDraftBridge() {}

    public static Map<String, Double> summarizeCappedBankStatementDraftsForManifest(List<CappedBankStatementDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedBankStatementDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionManifest> deriveCashPositionManifestsFromDraft(List<CappedBankStatementDraft> items) {
        List<CashPositionManifest> out = new ArrayList<>();
        for (CappedBankStatementDraft item : items) {
            CashPositionManifest derived = CashPositionManifests.newCashPositionManifest(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitCashPositionManifest(CashPositionManifest item) {
        return CappedBankStatementDraftPolicies.normalizeCappedBankStatementDraftCode(item.getCode());
    }
}
