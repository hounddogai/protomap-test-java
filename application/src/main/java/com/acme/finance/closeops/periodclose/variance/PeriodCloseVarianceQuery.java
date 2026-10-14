package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close variances. Empty fields match all. */
public record PeriodCloseVarianceQuery(String segment, double minWeight, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseVariance item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodCloseVariance> apply(List<PeriodCloseVariance> items) {
        List<PeriodCloseVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
