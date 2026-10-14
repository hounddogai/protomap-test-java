package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling headcount plan overrides. Empty fields match all. */
public record RollingHeadcountPlanOverrideQuery(String title, int minVersion, List<String> statuses, int limit) {
    public boolean matches(RollingHeadcountPlanOverride item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingHeadcountPlanOverride> apply(List<RollingHeadcountPlanOverride> items) {
        List<RollingHeadcountPlanOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
