package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects limit breach snapshots. Empty fields match all. */
public record LimitBreachSnapshotQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(LimitBreachSnapshot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LimitBreachSnapshot> apply(List<LimitBreachSnapshot> items) {
        List<LimitBreachSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
