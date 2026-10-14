package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive period close estimates. Empty fields match all. */
public record AdaptivePeriodCloseEstimateQuery(String label, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(AdaptivePeriodCloseEstimate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<AdaptivePeriodCloseEstimate> apply(List<AdaptivePeriodCloseEstimate> items) {
        List<AdaptivePeriodCloseEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
