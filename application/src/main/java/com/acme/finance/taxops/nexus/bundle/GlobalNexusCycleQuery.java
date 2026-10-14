package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global nexus cycles. Empty fields match all. */
public record GlobalNexusCycleQuery(String name, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(GlobalNexusCycle item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalNexusCycle> apply(List<GlobalNexusCycle> items) {
        List<GlobalNexusCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
