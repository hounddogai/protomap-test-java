package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy allocation baselines. Empty fields match all. */
public record LegacyAllocationBaselineQuery(String category, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(LegacyAllocationBaseline item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyAllocationBaseline> apply(List<LegacyAllocationBaseline> items) {
        List<LegacyAllocationBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
