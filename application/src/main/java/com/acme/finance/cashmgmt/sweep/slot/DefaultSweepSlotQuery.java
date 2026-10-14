package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default sweep slots. Empty fields match all. */
public record DefaultSweepSlotQuery(String category, int minSequence, List<String> statuses, int limit) {
    public boolean matches(DefaultSweepSlot item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<DefaultSweepSlot> apply(List<DefaultSweepSlot> items) {
        List<DefaultSweepSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
