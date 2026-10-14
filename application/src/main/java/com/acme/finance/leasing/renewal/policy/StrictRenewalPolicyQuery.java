package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict renewal policies. Empty fields match all. */
public record StrictRenewalPolicyQuery(String category, int minVersion, List<String> statuses, int limit) {
    public boolean matches(StrictRenewalPolicy item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<StrictRenewalPolicy> apply(List<StrictRenewalPolicy> items) {
        List<StrictRenewalPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
