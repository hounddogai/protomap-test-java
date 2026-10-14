package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan baselines. Empty fields match all. */
public record HeadcountPlanBaselineQuery(String segment, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanBaseline item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanBaseline> apply(List<HeadcountPlanBaseline> items) {
        List<HeadcountPlanBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
