package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects elimination rules. Empty fields match all. */
public record EliminationRuleQuery(String name, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(EliminationRule item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<EliminationRule> apply(List<EliminationRule> items) {
        List<EliminationRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
