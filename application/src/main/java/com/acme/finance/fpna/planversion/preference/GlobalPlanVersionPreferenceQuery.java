package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global plan version preferences. Empty fields match all. */
public record GlobalPlanVersionPreferenceQuery(String name, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(GlobalPlanVersionPreference item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalPlanVersionPreference> apply(List<GlobalPlanVersionPreference> items) {
        List<GlobalPlanVersionPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
