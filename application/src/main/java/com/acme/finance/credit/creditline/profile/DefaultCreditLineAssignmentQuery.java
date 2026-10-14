package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default credit line assignments. Empty fields match all. */
public record DefaultCreditLineAssignmentQuery(String region, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(DefaultCreditLineAssignment item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultCreditLineAssignment> apply(List<DefaultCreditLineAssignment> items) {
        List<DefaultCreditLineAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
