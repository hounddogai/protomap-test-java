package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional variance slots. Empty fields match all. */
public record RegionalVarianceSlotQuery(String unit, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(RegionalVarianceSlot item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalVarianceSlot> apply(List<RegionalVarianceSlot> items) {
        List<RegionalVarianceSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
