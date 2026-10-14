package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects nexus rollups. Empty fields match all. */
public record NexusRollupQuery(String label, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(NexusRollup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<NexusRollup> apply(List<NexusRollup> items) {
        List<NexusRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
