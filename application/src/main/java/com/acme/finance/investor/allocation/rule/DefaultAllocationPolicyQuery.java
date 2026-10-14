package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default allocation policies. Empty fields match all. */
public record DefaultAllocationPolicyQuery(String title, int minVersion, List<String> statuses, int limit) {
    public boolean matches(DefaultAllocationPolicy item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultAllocationPolicy> apply(List<DefaultAllocationPolicy> items) {
        List<DefaultAllocationPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
