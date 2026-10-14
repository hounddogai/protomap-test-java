package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional lease quotas. Empty fields match all. */
public record RegionalLeaseQuotaQuery(String category, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(RegionalLeaseQuota item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalLeaseQuota> apply(List<RegionalLeaseQuota> items) {
        List<RegionalLeaseQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
