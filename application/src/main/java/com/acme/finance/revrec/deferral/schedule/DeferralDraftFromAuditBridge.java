package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.revrec.standaloneprice.estimate.StandalonePriceAudit;
import com.acme.finance.revrec.standaloneprice.estimate.StandalonePriceTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralDraftFromAuditBridge {
    private DeferralDraftFromAuditBridge() {}

    public static Map<String, Double> summarizeStandalonePriceAuditsForDraft(List<StandalonePriceAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralDraft> deriveDeferralDraftsFromAudit(List<StandalonePriceAudit> items) {
        List<DeferralDraft> out = new ArrayList<>();
        for (StandalonePriceAudit item : items) {
            DeferralDraft derived = DeferralDrafts.newDeferralDraft(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignDeferralDraft(DeferralDraft item) {
        return StandalonePriceTemplatePolicies.standalonePriceTemplateBucket(item.weightedExposure());
    }
}
