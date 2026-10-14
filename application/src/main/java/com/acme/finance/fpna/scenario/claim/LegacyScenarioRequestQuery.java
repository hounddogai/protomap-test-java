package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy scenario requests. Empty fields match all. */
public record LegacyScenarioRequestQuery(String unit, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(LegacyScenarioRequest item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyScenarioRequest> apply(List<LegacyScenarioRequest> items) {
        List<LegacyScenarioRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
