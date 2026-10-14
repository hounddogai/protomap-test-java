package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default spend limit preferences. Empty fields match all. */
public record DefaultSpendLimitPreferenceQuery(String title, double minScore, List<String> statuses, int limit) {
    public boolean matches(DefaultSpendLimitPreference item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<DefaultSpendLimitPreference> apply(List<DefaultSpendLimitPreference> items) {
        List<DefaultSpendLimitPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
