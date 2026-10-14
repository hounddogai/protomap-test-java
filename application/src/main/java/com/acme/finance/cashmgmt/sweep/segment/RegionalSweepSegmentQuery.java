package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional sweep segments. Empty fields match all. */
public record RegionalSweepSegmentQuery(String name, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(RegionalSweepSegment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<RegionalSweepSegment> apply(List<RegionalSweepSegment> items) {
        List<RegionalSweepSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
