package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled consolidation claims. Empty fields match all. */
public record ScheduledConsolidationClaimQuery(String name, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(ScheduledConsolidationClaim item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<ScheduledConsolidationClaim> apply(List<ScheduledConsolidationClaim> items) {
        List<ScheduledConsolidationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
