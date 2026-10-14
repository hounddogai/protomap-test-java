package com.acme.finance.revrec.contract.batch;

import com.acme.finance.revrec.standaloneprice.draft.BatchedStandalonePricePreferencePolicies;
import com.acme.finance.revrec.standaloneprice.draft.StandalonePriceDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientContractTargetFromDraftBridge {
    private LenientContractTargetFromDraftBridge() {}

    public static Map<String, Double> summarizeStandalonePriceDraftsForTarget(List<StandalonePriceDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientContractTarget> deriveLenientContractTargetsFromDraft(List<StandalonePriceDraft> items) {
        List<LenientContractTarget> out = new ArrayList<>();
        for (StandalonePriceDraft item : items) {
            LenientContractTarget derived = LenientContractTargets.newLenientContractTarget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeLenientContractTarget(LenientContractTarget item) {
        return BatchedStandalonePricePreferencePolicies.classifyBatchedStandalonePricePreference(item.adjustedLoad());
    }
}
