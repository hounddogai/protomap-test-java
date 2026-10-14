package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scenario overrides. Empty fields match all. */
public record ScenarioOverrideQuery(String region, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(ScenarioOverride item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScenarioOverride> apply(List<ScenarioOverride> items) {
        List<ScenarioOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
