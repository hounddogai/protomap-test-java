package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default headcount plan assignments. Empty fields match all. */
public record DefaultHeadcountPlanAssignmentQuery(String segment, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(DefaultHeadcountPlanAssignment item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultHeadcountPlanAssignment> apply(List<DefaultHeadcountPlanAssignment> items) {
        List<DefaultHeadcountPlanAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
