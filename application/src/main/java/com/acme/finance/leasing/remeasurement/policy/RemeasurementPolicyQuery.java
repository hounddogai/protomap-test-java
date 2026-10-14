package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects remeasurement policies. Empty fields match all. */
public record RemeasurementPolicyQuery(String title, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(RemeasurementPolicy item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RemeasurementPolicy> apply(List<RemeasurementPolicy> items) {
        List<RemeasurementPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
