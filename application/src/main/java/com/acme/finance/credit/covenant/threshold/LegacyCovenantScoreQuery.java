package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy covenant scores. Empty fields match all. */
public record LegacyCovenantScoreQuery(String locale, int minPriority, List<String> statuses, int limit) {
    public boolean matches(LegacyCovenantScore item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyCovenantScore> apply(List<LegacyCovenantScore> items) {
        List<LegacyCovenantScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
