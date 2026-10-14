package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling scenario bundles. Empty fields match all. */
public record RollingScenarioBundleQuery(String title, int minRetries, List<String> statuses, int limit) {
    public boolean matches(RollingScenarioBundle item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingScenarioBundle> apply(List<RollingScenarioBundle> items) {
        List<RollingScenarioBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
