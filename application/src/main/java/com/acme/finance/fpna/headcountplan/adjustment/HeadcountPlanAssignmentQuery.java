package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan assignments. Empty fields match all. */
public record HeadcountPlanAssignmentQuery(String name, double minCost, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanAssignment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanAssignment> apply(List<HeadcountPlanAssignment> items) {
        List<HeadcountPlanAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
