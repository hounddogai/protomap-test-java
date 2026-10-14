package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default lease rules. Empty fields match all. */
public record DefaultLeaseRuleQuery(String label, int minRevision, List<String> statuses, int limit) {
    public boolean matches(DefaultLeaseRule item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultLeaseRule> apply(List<DefaultLeaseRule> items) {
        List<DefaultLeaseRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
