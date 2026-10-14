package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global nexus adjustments. Empty fields match all. */
public record GlobalNexusAdjustmentQuery(String name, double minRatio, List<String> statuses, int limit) {
    public boolean matches(GlobalNexusAdjustment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalNexusAdjustment> apply(List<GlobalNexusAdjustment> items) {
        List<GlobalNexusAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
