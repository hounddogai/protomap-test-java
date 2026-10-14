package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy plan version rollups. Empty fields match all. */
public record LegacyPlanVersionRollupQuery(String channel, double minCost, List<String> statuses, int limit) {
    public boolean matches(LegacyPlanVersionRollup item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyPlanVersionRollup> apply(List<LegacyPlanVersionRollup> items) {
        List<LegacyPlanVersionRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
