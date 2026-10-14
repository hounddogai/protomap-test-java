package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient credit line assignments. Empty fields match all. */
public record LenientCreditLineAssignmentQuery(String title, double minScore, List<String> statuses, int limit) {
    public boolean matches(LenientCreditLineAssignment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientCreditLineAssignment> apply(List<LenientCreditLineAssignment> items) {
        List<LenientCreditLineAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
