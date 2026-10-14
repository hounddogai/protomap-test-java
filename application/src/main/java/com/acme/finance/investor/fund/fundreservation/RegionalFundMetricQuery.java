package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional fund metrics. Empty fields match all. */
public record RegionalFundMetricQuery(String name, int minRevision, List<String> statuses, int limit) {
    public boolean matches(RegionalFundMetric item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalFundMetric> apply(List<RegionalFundMetric> items) {
        List<RegionalFundMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
