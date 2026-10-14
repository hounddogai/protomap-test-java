package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback scenario templates. Empty fields match all. */
public record FallbackScenarioTemplateQuery(String region, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(FallbackScenarioTemplate item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackScenarioTemplate> apply(List<FallbackScenarioTemplate> items) {
        List<FallbackScenarioTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
