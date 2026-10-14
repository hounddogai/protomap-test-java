package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched period close claims. Empty fields match all. */
public record BatchedPeriodCloseClaimQuery(String channel, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(BatchedPeriodCloseClaim item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<BatchedPeriodCloseClaim> apply(List<BatchedPeriodCloseClaim> items) {
        List<BatchedPeriodCloseClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
