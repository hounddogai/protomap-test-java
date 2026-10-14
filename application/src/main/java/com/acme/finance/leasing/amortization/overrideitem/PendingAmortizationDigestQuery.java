package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending amortization digests. Empty fields match all. */
public record PendingAmortizationDigestQuery(String segment, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(PendingAmortizationDigest item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<PendingAmortizationDigest> apply(List<PendingAmortizationDigest> items) {
        List<PendingAmortizationDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
