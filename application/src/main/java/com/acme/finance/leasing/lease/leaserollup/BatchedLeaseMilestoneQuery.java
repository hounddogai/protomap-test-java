package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched lease milestones. Empty fields match all. */
public record BatchedLeaseMilestoneQuery(String country, double minRate, List<String> statuses, int limit) {
    public boolean matches(BatchedLeaseMilestone item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedLeaseMilestone> apply(List<BatchedLeaseMilestone> items) {
        List<BatchedLeaseMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
