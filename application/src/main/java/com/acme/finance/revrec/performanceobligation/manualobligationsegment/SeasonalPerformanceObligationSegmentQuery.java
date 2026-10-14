package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal performance obligation segments. Empty fields match all. */
public record SeasonalPerformanceObligationSegmentQuery(
        String region,
        int minStartsAt,
        List<String> statuses,
        int limit) {
    public boolean matches(SeasonalPerformanceObligationSegment item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalPerformanceObligationSegment> apply(List<SeasonalPerformanceObligationSegment> items) {
        List<SeasonalPerformanceObligationSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
