package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling limit breach overrides. Empty fields match all. */
public record RollingLimitBreachOverrideQuery(String segment, double minWeight, List<String> statuses, int limit) {
    public boolean matches(RollingLimitBreachOverride item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingLimitBreachOverride> apply(List<RollingLimitBreachOverride> items) {
        List<RollingLimitBreachOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
