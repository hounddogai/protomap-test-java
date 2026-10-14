package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional limit breach snapshots. Empty fields match all. */
public record RegionalLimitBreachSnapshotQuery(String source, double minRate, List<String> statuses, int limit) {
    public boolean matches(RegionalLimitBreachSnapshot item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalLimitBreachSnapshot> apply(List<RegionalLimitBreachSnapshot> items) {
        List<RegionalLimitBreachSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
