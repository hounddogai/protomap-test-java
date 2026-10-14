package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects forecast records. Empty fields match all. */
public record ForecastRecordQuery(String segment, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(ForecastRecord item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ForecastRecord> apply(List<ForecastRecord> items) {
        List<ForecastRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
