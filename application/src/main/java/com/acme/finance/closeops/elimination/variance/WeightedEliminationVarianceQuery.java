package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted elimination variances. Empty fields match all. */
public record WeightedEliminationVarianceQuery(String label, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(WeightedEliminationVariance item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<WeightedEliminationVariance> apply(List<WeightedEliminationVariance> items) {
        List<WeightedEliminationVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
