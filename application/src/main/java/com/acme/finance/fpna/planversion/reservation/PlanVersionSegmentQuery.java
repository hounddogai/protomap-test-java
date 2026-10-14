package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects plan version segments. Empty fields match all. */
public record PlanVersionSegmentQuery(String unit, double minRatio, List<String> statuses, int limit) {
    public boolean matches(PlanVersionSegment item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PlanVersionSegment> apply(List<PlanVersionSegment> items) {
        List<PlanVersionSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
