package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close scores. Empty fields match all. */
public record PeriodCloseScoreQuery(String name, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseScore item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodCloseScore> apply(List<PeriodCloseScore> items) {
        List<PeriodCloseScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
