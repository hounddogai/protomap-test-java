package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional scenario audits. Empty fields match all. */
public record RegionalScenarioAuditQuery(String country, double minScore, List<String> statuses, int limit) {
    public boolean matches(RegionalScenarioAudit item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<RegionalScenarioAudit> apply(List<RegionalScenarioAudit> items) {
        List<RegionalScenarioAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
