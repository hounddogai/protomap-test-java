package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual sweep batches. Empty fields match all. */
public record ManualSweepBatchQuery(String name, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(ManualSweepBatch item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualSweepBatch> apply(List<ManualSweepBatch> items) {
        List<ManualSweepBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
