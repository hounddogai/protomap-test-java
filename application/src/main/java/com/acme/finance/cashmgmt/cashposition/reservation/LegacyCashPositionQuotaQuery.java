package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy cash position quotas. Empty fields match all. */
public record LegacyCashPositionQuotaQuery(String country, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(LegacyCashPositionQuota item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyCashPositionQuota> apply(List<LegacyCashPositionQuota> items) {
        List<LegacyCashPositionQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
