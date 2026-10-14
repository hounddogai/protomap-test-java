package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects schedule batches. Empty fields match all. */
public record ScheduleBatchQuery(String label, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(ScheduleBatch item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<ScheduleBatch> apply(List<ScheduleBatch> items) {
        List<ScheduleBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
