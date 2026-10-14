package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled allocation digests. Empty fields match all. */
public record ScheduledAllocationDigestQuery(String name, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(ScheduledAllocationDigest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledAllocationDigest> apply(List<ScheduledAllocationDigest> items) {
        List<ScheduledAllocationDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
