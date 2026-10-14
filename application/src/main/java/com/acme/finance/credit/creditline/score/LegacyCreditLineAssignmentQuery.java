package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy credit line assignments. Empty fields match all. */
public record LegacyCreditLineAssignmentQuery(String name, double minAmount, List<String> statuses, int limit) {
    public boolean matches(LegacyCreditLineAssignment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyCreditLineAssignment> apply(List<LegacyCreditLineAssignment> items) {
        List<LegacyCreditLineAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
