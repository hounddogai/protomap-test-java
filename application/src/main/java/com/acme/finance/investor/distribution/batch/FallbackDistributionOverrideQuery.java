package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback distribution overrides. Empty fields match all. */
public record FallbackDistributionOverrideQuery(String title, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(FallbackDistributionOverride item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<FallbackDistributionOverride> apply(List<FallbackDistributionOverride> items) {
        List<FallbackDistributionOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
