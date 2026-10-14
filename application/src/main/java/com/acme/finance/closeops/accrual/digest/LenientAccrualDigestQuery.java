package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient accrual digests. Empty fields match all. */
public record LenientAccrualDigestQuery(String region, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(LenientAccrualDigest item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientAccrualDigest> apply(List<LenientAccrualDigest> items) {
        List<LenientAccrualDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
