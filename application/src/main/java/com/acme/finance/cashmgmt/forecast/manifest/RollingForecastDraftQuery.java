package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling forecast drafts. Empty fields match all. */
public record RollingForecastDraftQuery(String region, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(RollingForecastDraft item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingForecastDraft> apply(List<RollingForecastDraft> items) {
        List<RollingForecastDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
