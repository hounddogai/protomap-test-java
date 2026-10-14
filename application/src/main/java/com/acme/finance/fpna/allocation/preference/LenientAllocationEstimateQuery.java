package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient allocation estimates. Empty fields match all. */
public record LenientAllocationEstimateQuery(String label, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(LenientAllocationEstimate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<LenientAllocationEstimate> apply(List<LenientAllocationEstimate> items) {
        List<LenientAllocationEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
