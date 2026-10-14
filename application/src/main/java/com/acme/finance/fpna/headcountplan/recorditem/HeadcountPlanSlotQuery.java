package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan slots. Empty fields match all. */
public record HeadcountPlanSlotQuery(String segment, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanSlot item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<HeadcountPlanSlot> apply(List<HeadcountPlanSlot> items) {
        List<HeadcountPlanSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
