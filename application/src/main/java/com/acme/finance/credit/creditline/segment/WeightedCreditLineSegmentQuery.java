package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted credit line segments. Empty fields match all. */
public record WeightedCreditLineSegmentQuery(String country, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(WeightedCreditLineSegment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedCreditLineSegment> apply(List<WeightedCreditLineSegment> items) {
        List<WeightedCreditLineSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
