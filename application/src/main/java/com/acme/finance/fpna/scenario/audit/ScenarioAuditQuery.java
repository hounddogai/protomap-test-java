package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scenario audits. Empty fields match all. */
public record ScenarioAuditQuery(String title, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(ScenarioAudit item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScenarioAudit> apply(List<ScenarioAudit> items) {
        List<ScenarioAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
