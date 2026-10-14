package com.acme.finance.credit.exposure.entry;

import com.acme.finance.credit.rating.draft.LenientRatingForecastPolicies;
import com.acme.finance.credit.rating.draft.StrictRatingDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredExposureQuotaFromDraftBridge {
    private TieredExposureQuotaFromDraftBridge() {}

    public static Map<String, Double> summarizeStrictRatingDraftsForQuota(List<StrictRatingDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictRatingDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredExposureQuota> deriveTieredExposureQuotasFromDraft(List<StrictRatingDraft> items) {
        List<TieredExposureQuota> out = new ArrayList<>();
        for (StrictRatingDraft item : items) {
            TieredExposureQuota derived = TieredExposureQuotas.newTieredExposureQuota(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleTieredExposureQuota(TieredExposureQuota item) {
        return LenientRatingForecastPolicies.normalizeLenientRatingForecastCode(item.getCode());
    }
}
