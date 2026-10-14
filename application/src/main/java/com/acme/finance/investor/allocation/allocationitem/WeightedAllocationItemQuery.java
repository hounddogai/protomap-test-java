package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted allocation items. Empty fields match all. */
public record WeightedAllocationItemQuery(String label, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(WeightedAllocationItem item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedAllocationItem> apply(List<WeightedAllocationItem> items) {
        List<WeightedAllocationItem> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
