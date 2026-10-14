package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional billing segments. Empty fields match all. */
public record RegionalBillingSegmentQuery(String segment, int minPriority, List<String> statuses, int limit) {
    public boolean matches(RegionalBillingSegment item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalBillingSegment> apply(List<RegionalBillingSegment> items) {
        List<RegionalBillingSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
