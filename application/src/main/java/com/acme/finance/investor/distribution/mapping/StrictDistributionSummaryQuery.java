package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict distribution summaries. Empty fields match all. */
public record StrictDistributionSummaryQuery(String source, double minRate, List<String> statuses, int limit) {
    public boolean matches(StrictDistributionSummary item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictDistributionSummary> apply(List<StrictDistributionSummary> items) {
        List<StrictDistributionSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
