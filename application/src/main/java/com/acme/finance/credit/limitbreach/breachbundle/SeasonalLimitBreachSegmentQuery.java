package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal limit breach segments. Empty fields match all. */
public record SeasonalLimitBreachSegmentQuery(
        String segment,
        int minDurationMinutes,
        List<String> statuses,
        int limit) {
    public boolean matches(SeasonalLimitBreachSegment item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalLimitBreachSegment> apply(List<SeasonalLimitBreachSegment> items) {
        List<SeasonalLimitBreachSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
