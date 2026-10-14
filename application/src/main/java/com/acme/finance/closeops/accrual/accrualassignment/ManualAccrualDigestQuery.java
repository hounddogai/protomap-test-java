package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual accrual digests. Empty fields match all. */
public record ManualAccrualDigestQuery(String name, int minRetries, List<String> statuses, int limit) {
    public boolean matches(ManualAccrualDigest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualAccrualDigest> apply(List<ManualAccrualDigest> items) {
        List<ManualAccrualDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
