package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan overrides. Empty fields match all. */
public record HeadcountPlanOverrideQuery(String category, double minAmount, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanOverride item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanOverride> apply(List<HeadcountPlanOverride> items) {
        List<HeadcountPlanOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
