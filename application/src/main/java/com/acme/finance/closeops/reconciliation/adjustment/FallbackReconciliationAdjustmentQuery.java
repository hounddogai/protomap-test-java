package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback reconciliation adjustments. Empty fields match all. */
public record FallbackReconciliationAdjustmentQuery(String channel, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(FallbackReconciliationAdjustment item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackReconciliationAdjustment> apply(List<FallbackReconciliationAdjustment> items) {
        List<FallbackReconciliationAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
