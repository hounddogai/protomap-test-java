package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects spend limit preferences. Empty fields match all. */
public record SpendLimitPreferenceQuery(String category, double minMargin, List<String> statuses, int limit) {
    public boolean matches(SpendLimitPreference item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SpendLimitPreference> apply(List<SpendLimitPreference> items) {
        List<SpendLimitPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
