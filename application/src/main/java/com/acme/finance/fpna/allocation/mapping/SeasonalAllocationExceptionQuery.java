package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal allocation exceptions. Empty fields match all. */
public record SeasonalAllocationExceptionQuery(String country, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(SeasonalAllocationException item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalAllocationException> apply(List<SeasonalAllocationException> items) {
        List<SeasonalAllocationException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
