package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional lease scores. Empty fields match all. */
public record RegionalLeaseScoreQuery(String name, double minRatio, List<String> statuses, int limit) {
    public boolean matches(RegionalLeaseScore item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalLeaseScore> apply(List<RegionalLeaseScore> items) {
        List<RegionalLeaseScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
