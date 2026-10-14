package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling covenant baselines. Empty fields match all. */
public record RollingCovenantBaselineQuery(String title, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(RollingCovenantBaseline item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingCovenantBaseline> apply(List<RollingCovenantBaseline> items) {
        List<RollingCovenantBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
