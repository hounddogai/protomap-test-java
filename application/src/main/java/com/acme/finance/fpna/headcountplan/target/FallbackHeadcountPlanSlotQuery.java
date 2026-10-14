package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback headcount plan slots. Empty fields match all. */
public record FallbackHeadcountPlanSlotQuery(String name, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(FallbackHeadcountPlanSlot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackHeadcountPlanSlot> apply(List<FallbackHeadcountPlanSlot> items) {
        List<FallbackHeadcountPlanSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
