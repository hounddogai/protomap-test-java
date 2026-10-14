package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient sweep overrides. Empty fields match all. */
public record LenientSweepOverrideQuery(String category, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(LenientSweepOverride item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<LenientSweepOverride> apply(List<LenientSweepOverride> items) {
        List<LenientSweepOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
