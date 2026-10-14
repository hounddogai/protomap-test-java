package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.cashmgmt.pool.notice.PoolNoticePolicies;
import com.acme.finance.cashmgmt.pool.notice.PoolRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictForecastDraftFromRequestBridge {
    private StrictForecastDraftFromRequestBridge() {}

    public static Map<String, Double> summarizePoolRequestsForDraft(List<PoolRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StrictForecastDraft> deriveStrictForecastDraftsFromRequest(List<PoolRequest> items) {
        List<StrictForecastDraft> out = new ArrayList<>();
        for (PoolRequest item : items) {
            StrictForecastDraft derived = StrictForecastDrafts.newStrictForecastDraft(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignStrictForecastDraft(StrictForecastDraft item) {
        return PoolNoticePolicies.normalizePoolNoticeCode(item.getCode());
    }
}
