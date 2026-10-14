package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientTaxReturnDraftReports {
    private LenientTaxReturnDraftReports() {}

    public static LenientTaxReturnDraftReport buildLenientTaxReturnDraftReport(String title, List<LenientTaxReturnDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientTaxReturnDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientTaxReturnDraftReport(title, totals, counts, clock.now());
    }
}
