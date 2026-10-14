package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict plan version ledgers. Empty fields match all. */
public record StrictPlanVersionLedgerQuery(String title, int minPriority, List<String> statuses, int limit) {
    public boolean matches(StrictPlanVersionLedger item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictPlanVersionLedger> apply(List<StrictPlanVersionLedger> items) {
        List<StrictPlanVersionLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
