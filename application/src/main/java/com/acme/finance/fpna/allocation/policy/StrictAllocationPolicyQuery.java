package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict allocation policies. Empty fields match all. */
public record StrictAllocationPolicyQuery(String name, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(StrictAllocationPolicy item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<StrictAllocationPolicy> apply(List<StrictAllocationPolicy> items) {
        List<StrictAllocationPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
