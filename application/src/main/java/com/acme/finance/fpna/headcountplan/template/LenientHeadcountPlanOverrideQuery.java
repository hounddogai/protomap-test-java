package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient headcount plan overrides. Empty fields match all. */
public record LenientHeadcountPlanOverrideQuery(String category, int minRetries, List<String> statuses, int limit) {
    public boolean matches(LenientHeadcountPlanOverride item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<LenientHeadcountPlanOverride> apply(List<LenientHeadcountPlanOverride> items) {
        List<LenientHeadcountPlanOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
