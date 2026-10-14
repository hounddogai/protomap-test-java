package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted filing estimates. Empty fields match all. */
public record WeightedFilingEstimateQuery(String segment, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(WeightedFilingEstimate item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedFilingEstimate> apply(List<WeightedFilingEstimate> items) {
        List<WeightedFilingEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
