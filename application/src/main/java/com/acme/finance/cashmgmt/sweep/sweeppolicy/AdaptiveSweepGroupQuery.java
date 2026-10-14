package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive sweep groups. Empty fields match all. */
public record AdaptiveSweepGroupQuery(String label, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(AdaptiveSweepGroup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveSweepGroup> apply(List<AdaptiveSweepGroup> items) {
        List<AdaptiveSweepGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
