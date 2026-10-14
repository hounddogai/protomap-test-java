package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary headcount plan estimates. Empty fields match all. */
public record PrimaryHeadcountPlanEstimateQuery(String unit, int minRevision, List<String> statuses, int limit) {
    public boolean matches(PrimaryHeadcountPlanEstimate item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryHeadcountPlanEstimate> apply(List<PrimaryHeadcountPlanEstimate> items) {
        List<PrimaryHeadcountPlanEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
