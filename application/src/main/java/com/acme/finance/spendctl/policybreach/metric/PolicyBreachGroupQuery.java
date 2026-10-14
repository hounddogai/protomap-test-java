package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach groups. Empty fields match all. */
public record PolicyBreachGroupQuery(String source, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachGroup item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachGroup> apply(List<PolicyBreachGroup> items) {
        List<PolicyBreachGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
