package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual headcount plan preferences. Empty fields match all. */
public record ManualHeadcountPlanPreferenceQuery(String title, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(ManualHeadcountPlanPreference item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualHeadcountPlanPreference> apply(List<ManualHeadcountPlanPreference> items) {
        List<ManualHeadcountPlanPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
