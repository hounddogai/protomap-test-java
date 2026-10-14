package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary limit breach snapshots. Empty fields match all. */
public record PrimaryLimitBreachSnapshotQuery(String source, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(PrimaryLimitBreachSnapshot item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryLimitBreachSnapshot> apply(List<PrimaryLimitBreachSnapshot> items) {
        List<PrimaryLimitBreachSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
