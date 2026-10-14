package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled accrual digests. Empty fields match all. */
public record ScheduledAccrualDigestQuery(String label, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(ScheduledAccrualDigest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledAccrualDigest> apply(List<ScheduledAccrualDigest> items) {
        List<ScheduledAccrualDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
