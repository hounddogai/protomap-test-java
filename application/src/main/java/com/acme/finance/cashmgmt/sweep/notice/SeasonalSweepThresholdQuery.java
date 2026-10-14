package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal sweep thresholds. Empty fields match all. */
public record SeasonalSweepThresholdQuery(String country, int minRevision, List<String> statuses, int limit) {
    public boolean matches(SeasonalSweepThreshold item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalSweepThreshold> apply(List<SeasonalSweepThreshold> items) {
        List<SeasonalSweepThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
