package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global sweep slots. Empty fields match all. */
public record GlobalSweepSlotQuery(String name, int minVersion, List<String> statuses, int limit) {
    public boolean matches(GlobalSweepSlot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalSweepSlot> apply(List<GlobalSweepSlot> items) {
        List<GlobalSweepSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
