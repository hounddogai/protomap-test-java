package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal lease thresholds. Empty fields match all. */
public record SeasonalLeaseThresholdQuery(String segment, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(SeasonalLeaseThreshold item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalLeaseThreshold> apply(List<SeasonalLeaseThreshold> items) {
        List<SeasonalLeaseThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
