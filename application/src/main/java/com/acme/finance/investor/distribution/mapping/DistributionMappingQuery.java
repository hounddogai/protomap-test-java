package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects distribution mappings. Empty fields match all. */
public record DistributionMappingQuery(String title, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(DistributionMapping item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DistributionMapping> apply(List<DistributionMapping> items) {
        List<DistributionMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
