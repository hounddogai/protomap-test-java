package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price allocations. Empty fields match all. */
public record StandalonePriceAllocationQuery(String label, int minPriority, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceAllocation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StandalonePriceAllocation> apply(List<StandalonePriceAllocation> items) {
        List<StandalonePriceAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
