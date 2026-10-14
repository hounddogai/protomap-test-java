package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return assignments. Empty fields match all. */
public record StatutoryReturnAssignmentQuery(String title, double minMargin, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnAssignment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnAssignment> apply(List<StatutoryReturnAssignment> items) {
        List<StatutoryReturnAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
