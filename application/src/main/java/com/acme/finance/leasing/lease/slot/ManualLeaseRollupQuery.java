package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual lease rollups. Empty fields match all. */
public record ManualLeaseRollupQuery(String country, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(ManualLeaseRollup item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualLeaseRollup> apply(List<ManualLeaseRollup> items) {
        List<ManualLeaseRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
