package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional allocation items. Empty fields match all. */
public record RegionalAllocationItemQuery(String source, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(RegionalAllocationItem item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalAllocationItem> apply(List<RegionalAllocationItem> items) {
        List<RegionalAllocationItem> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
