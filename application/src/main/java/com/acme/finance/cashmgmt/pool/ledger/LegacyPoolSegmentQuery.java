package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy pool segments. Empty fields match all. */
public record LegacyPoolSegmentQuery(String region, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(LegacyPoolSegment item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyPoolSegment> apply(List<LegacyPoolSegment> items) {
        List<LegacyPoolSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
