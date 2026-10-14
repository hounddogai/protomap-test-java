package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback sweep ledgers. Empty fields match all. */
public record FallbackSweepLedgerQuery(String label, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(FallbackSweepLedger item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackSweepLedger> apply(List<FallbackSweepLedger> items) {
        List<FallbackSweepLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
