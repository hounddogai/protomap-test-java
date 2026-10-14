package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects limit breach overrides. Empty fields match all. */
public record LimitBreachOverrideQuery(String label, int minSequence, List<String> statuses, int limit) {
    public boolean matches(LimitBreachOverride item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<LimitBreachOverride> apply(List<LimitBreachOverride> items) {
        List<LimitBreachOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
