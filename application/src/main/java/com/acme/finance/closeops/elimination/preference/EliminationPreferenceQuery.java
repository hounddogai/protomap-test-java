package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects elimination preferences. Empty fields match all. */
public record EliminationPreferenceQuery(String segment, double minBudget, List<String> statuses, int limit) {
    public boolean matches(EliminationPreference item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<EliminationPreference> apply(List<EliminationPreference> items) {
        List<EliminationPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
