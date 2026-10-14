package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default policy breach groups. Empty fields match all. */
public record DefaultPolicyBreachGroupQuery(String source, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(DefaultPolicyBreachGroup item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultPolicyBreachGroup> apply(List<DefaultPolicyBreachGroup> items) {
        List<DefaultPolicyBreachGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
