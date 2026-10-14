package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan ledgers. Empty fields match all. */
public record HeadcountPlanLedgerQuery(String label, int minRevision, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanLedger item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanLedger> apply(List<HeadcountPlanLedger> items) {
        List<HeadcountPlanLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
