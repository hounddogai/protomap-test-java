package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan rollups. Empty fields match all. */
public record HeadcountPlanRollupQuery(String label, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanRollup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanRollup> apply(List<HeadcountPlanRollup> items) {
        List<HeadcountPlanRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
