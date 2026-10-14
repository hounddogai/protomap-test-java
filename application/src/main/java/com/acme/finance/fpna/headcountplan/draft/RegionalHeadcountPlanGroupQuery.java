package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional headcount plan groups. Empty fields match all. */
public record RegionalHeadcountPlanGroupQuery(String source, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(RegionalHeadcountPlanGroup item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalHeadcountPlanGroup> apply(List<RegionalHeadcountPlanGroup> items) {
        List<RegionalHeadcountPlanGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
