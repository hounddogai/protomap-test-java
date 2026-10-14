package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach cycles. Empty fields match all. */
public record PolicyBreachCycleQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachCycle item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachCycle> apply(List<PolicyBreachCycle> items) {
        List<PolicyBreachCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
