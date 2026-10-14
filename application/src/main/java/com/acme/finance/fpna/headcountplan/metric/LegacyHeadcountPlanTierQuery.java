package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy headcount plan tiers. Empty fields match all. */
public record LegacyHeadcountPlanTierQuery(String category, int minPriority, List<String> statuses, int limit) {
    public boolean matches(LegacyHeadcountPlanTier item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyHeadcountPlanTier> apply(List<LegacyHeadcountPlanTier> items) {
        List<LegacyHeadcountPlanTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
