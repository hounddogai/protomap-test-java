package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered lease scores. Empty fields match all. */
public record TieredLeaseScoreQuery(String title, int minVersion, List<String> statuses, int limit) {
    public boolean matches(TieredLeaseScore item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredLeaseScore> apply(List<TieredLeaseScore> items) {
        List<TieredLeaseScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
