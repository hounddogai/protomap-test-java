package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal distribution targets. Empty fields match all. */
public record SeasonalDistributionTargetQuery(String segment, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(SeasonalDistributionTarget item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalDistributionTarget> apply(List<SeasonalDistributionTarget> items) {
        List<SeasonalDistributionTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
