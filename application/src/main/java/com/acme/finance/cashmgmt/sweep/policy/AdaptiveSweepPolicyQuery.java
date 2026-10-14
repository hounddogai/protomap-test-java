package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive sweep policies. Empty fields match all. */
public record AdaptiveSweepPolicyQuery(String label, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(AdaptiveSweepPolicy item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveSweepPolicy> apply(List<AdaptiveSweepPolicy> items) {
        List<AdaptiveSweepPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
