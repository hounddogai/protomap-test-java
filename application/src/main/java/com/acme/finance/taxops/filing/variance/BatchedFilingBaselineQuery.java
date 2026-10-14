package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched filing baselines. Empty fields match all. */
public record BatchedFilingBaselineQuery(String segment, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(BatchedFilingBaseline item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<BatchedFilingBaseline> apply(List<BatchedFilingBaseline> items) {
        List<BatchedFilingBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
