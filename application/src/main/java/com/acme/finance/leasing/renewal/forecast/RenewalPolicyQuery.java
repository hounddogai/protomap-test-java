package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects renewal policies. Empty fields match all. */
public record RenewalPolicyQuery(String source, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(RenewalPolicy item) {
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

    public List<RenewalPolicy> apply(List<RenewalPolicy> items) {
        List<RenewalPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
