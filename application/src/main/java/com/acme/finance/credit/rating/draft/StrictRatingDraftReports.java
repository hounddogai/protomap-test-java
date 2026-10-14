package com.acme.finance.credit.rating.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StrictRatingDraftReports {
    private StrictRatingDraftReports() {}

    public static StrictRatingDraftReport buildStrictRatingDraftReport(String title, List<StrictRatingDraft> items, Clock clock) {
        Map<String, List<StrictRatingDraft>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StrictRatingDraft>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StrictRatingDraft> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StrictRatingDraftReport(title, totals, counts, clock.now());
    }
}
