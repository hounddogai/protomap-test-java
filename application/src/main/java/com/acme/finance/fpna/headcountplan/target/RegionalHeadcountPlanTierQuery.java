package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional headcount plan tiers. Empty fields match all. */
public record RegionalHeadcountPlanTierQuery(String country, int minPriority, List<String> statuses, int limit) {
    public boolean matches(RegionalHeadcountPlanTier item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<RegionalHeadcountPlanTier> apply(List<RegionalHeadcountPlanTier> items) {
        List<RegionalHeadcountPlanTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
