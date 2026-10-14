package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global sweep bundles. Empty fields match all. */
public record GlobalSweepBundleQuery(String category, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(GlobalSweepBundle item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalSweepBundle> apply(List<GlobalSweepBundle> items) {
        List<GlobalSweepBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
