package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling reconciliation segments. Empty fields match all. */
public record RollingReconciliationSegmentQuery(String name, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(RollingReconciliationSegment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingReconciliationSegment> apply(List<RollingReconciliationSegment> items) {
        List<RollingReconciliationSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
