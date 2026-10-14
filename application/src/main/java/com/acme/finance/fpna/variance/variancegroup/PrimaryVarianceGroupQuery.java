package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary variance groups. Empty fields match all. */
public record PrimaryVarianceGroupQuery(String segment, double minCost, List<String> statuses, int limit) {
    public boolean matches(PrimaryVarianceGroup item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<PrimaryVarianceGroup> apply(List<PrimaryVarianceGroup> items) {
        List<PrimaryVarianceGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
