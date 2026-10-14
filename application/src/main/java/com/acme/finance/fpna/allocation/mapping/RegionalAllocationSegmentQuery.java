package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional allocation segments. Empty fields match all. */
public record RegionalAllocationSegmentQuery(String title, double minScore, List<String> statuses, int limit) {
    public boolean matches(RegionalAllocationSegment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalAllocationSegment> apply(List<RegionalAllocationSegment> items) {
        List<RegionalAllocationSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
