package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy allocation mappings. Empty fields match all. */
public record LegacyAllocationMappingQuery(String channel, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(LegacyAllocationMapping item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyAllocationMapping> apply(List<LegacyAllocationMapping> items) {
        List<LegacyAllocationMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
