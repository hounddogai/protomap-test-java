package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped period close rules. Empty fields match all. */
public record CappedPeriodCloseRuleQuery(String label, int minVersion, List<String> statuses, int limit) {
    public boolean matches(CappedPeriodCloseRule item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<CappedPeriodCloseRule> apply(List<CappedPeriodCloseRule> items) {
        List<CappedPeriodCloseRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
