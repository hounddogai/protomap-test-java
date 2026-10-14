package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects consolidation cycles. Empty fields match all. */
public record ConsolidationCycleQuery(String label, double minScore, List<String> statuses, int limit) {
    public boolean matches(ConsolidationCycle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<ConsolidationCycle> apply(List<ConsolidationCycle> items) {
        List<ConsolidationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
