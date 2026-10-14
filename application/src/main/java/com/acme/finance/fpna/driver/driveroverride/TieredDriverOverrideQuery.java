package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered driver overrides. Empty fields match all. */
public record TieredDriverOverrideQuery(String segment, int minLimit, List<String> statuses, int limit) {
    public boolean matches(TieredDriverOverride item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredDriverOverride> apply(List<TieredDriverOverride> items) {
        List<TieredDriverOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
