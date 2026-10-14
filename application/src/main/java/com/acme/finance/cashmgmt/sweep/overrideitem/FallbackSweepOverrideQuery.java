package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback sweep overrides. Empty fields match all. */
public record FallbackSweepOverrideQuery(String name, int minSequence, List<String> statuses, int limit) {
    public boolean matches(FallbackSweepOverride item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackSweepOverride> apply(List<FallbackSweepOverride> items) {
        List<FallbackSweepOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
