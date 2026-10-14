package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary schedule batches. Empty fields match all. */
public record PrimaryScheduleBatchQuery(String category, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(PrimaryScheduleBatch item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryScheduleBatch> apply(List<PrimaryScheduleBatch> items) {
        List<PrimaryScheduleBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
