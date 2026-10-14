package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scenario ledgers. Empty fields match all. */
public record ScenarioLedgerQuery(String unit, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(ScenarioLedger item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScenarioLedger> apply(List<ScenarioLedger> items) {
        List<ScenarioLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
