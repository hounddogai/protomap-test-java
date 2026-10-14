package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects sweep scores. Empty fields match all. */
public record SweepScoreQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(SweepScore item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SweepScore> apply(List<SweepScore> items) {
        List<SweepScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
