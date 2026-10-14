package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending headcount plan ledgers. Empty fields match all. */
public record PendingHeadcountPlanLedgerQuery(String unit, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(PendingHeadcountPlanLedger item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingHeadcountPlanLedger> apply(List<PendingHeadcountPlanLedger> items) {
        List<PendingHeadcountPlanLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
