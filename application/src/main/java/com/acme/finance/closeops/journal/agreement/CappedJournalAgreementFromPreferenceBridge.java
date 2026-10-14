package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.closeops.journal.schedule.AdaptiveJournalAdjustmentPolicies;
import com.acme.finance.closeops.journal.schedule.DefaultJournalPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedJournalAgreementFromPreferenceBridge {
    private CappedJournalAgreementFromPreferenceBridge() {}

    public static Map<String, Double> summarizeDefaultJournalPreferencesForAgreement(List<DefaultJournalPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultJournalPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedJournalAgreement> deriveCappedJournalAgreementsFromPreference(List<DefaultJournalPreference> items) {
        List<CappedJournalAgreement> out = new ArrayList<>();
        for (DefaultJournalPreference item : items) {
            CappedJournalAgreement derived = CappedJournalAgreements.newCappedJournalAgreement(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeCappedJournalAgreement(CappedJournalAgreement item) {
        return AdaptiveJournalAdjustmentPolicies.classifyAdaptiveJournalAdjustment(item.weightedVolume());
    }
}
