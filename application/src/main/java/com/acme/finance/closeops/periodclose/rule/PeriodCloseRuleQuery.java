package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close rules. Empty fields match all. */
public record PeriodCloseRuleQuery(String name, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseRule item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodCloseRule> apply(List<PeriodCloseRule> items) {
        List<PeriodCloseRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
