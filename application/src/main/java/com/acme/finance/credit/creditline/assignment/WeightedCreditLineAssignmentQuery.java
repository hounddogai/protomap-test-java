package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted credit line assignments. Empty fields match all. */
public record WeightedCreditLineAssignmentQuery(String region, int minSequence, List<String> statuses, int limit) {
    public boolean matches(WeightedCreditLineAssignment item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<WeightedCreditLineAssignment> apply(List<WeightedCreditLineAssignment> items) {
        List<WeightedCreditLineAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
