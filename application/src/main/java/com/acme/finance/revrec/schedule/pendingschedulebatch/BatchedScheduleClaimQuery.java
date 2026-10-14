package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched schedule claims. Empty fields match all. */
public record BatchedScheduleClaimQuery(String name, double minScore, List<String> statuses, int limit) {
    public boolean matches(BatchedScheduleClaim item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedScheduleClaim> apply(List<BatchedScheduleClaim> items) {
        List<BatchedScheduleClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
