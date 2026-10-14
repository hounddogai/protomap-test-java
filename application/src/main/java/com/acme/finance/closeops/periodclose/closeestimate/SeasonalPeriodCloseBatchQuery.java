package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal period close batches. Empty fields match all. */
public record SeasonalPeriodCloseBatchQuery(String segment, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(SeasonalPeriodCloseBatch item) {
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

    public List<SeasonalPeriodCloseBatch> apply(List<SeasonalPeriodCloseBatch> items) {
        List<SeasonalPeriodCloseBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
