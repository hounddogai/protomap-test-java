package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled nav quotas. Empty fields match all. */
public record ScheduledNavQuotaQuery(String country, double minAmount, List<String> statuses, int limit) {
    public boolean matches(ScheduledNavQuota item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledNavQuota> apply(List<ScheduledNavQuota> items) {
        List<ScheduledNavQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
