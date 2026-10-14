package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default elimination variances. Empty fields match all. */
public record DefaultEliminationVarianceQuery(String segment, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(DefaultEliminationVariance item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultEliminationVariance> apply(List<DefaultEliminationVariance> items) {
        List<DefaultEliminationVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
