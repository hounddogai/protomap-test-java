package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global consolidation rollups. Empty fields match all. */
public record GlobalConsolidationRollupQuery(String unit, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(GlobalConsolidationRollup item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalConsolidationRollup> apply(List<GlobalConsolidationRollup> items) {
        List<GlobalConsolidationRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
