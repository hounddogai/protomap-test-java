package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending headcount plan overrides. Empty fields match all. */
public record PendingHeadcountPlanOverrideQuery(String region, double minScore, List<String> statuses, int limit) {
    public boolean matches(PendingHeadcountPlanOverride item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<PendingHeadcountPlanOverride> apply(List<PendingHeadcountPlanOverride> items) {
        List<PendingHeadcountPlanOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
