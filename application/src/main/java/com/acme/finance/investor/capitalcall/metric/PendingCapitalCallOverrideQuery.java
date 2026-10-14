package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending capital call overrides. Empty fields match all. */
public record PendingCapitalCallOverrideQuery(String source, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(PendingCapitalCallOverride item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<PendingCapitalCallOverride> apply(List<PendingCapitalCallOverride> items) {
        List<PendingCapitalCallOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
