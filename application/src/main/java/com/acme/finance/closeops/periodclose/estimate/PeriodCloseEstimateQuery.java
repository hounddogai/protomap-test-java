package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close estimates. Empty fields match all. */
public record PeriodCloseEstimateQuery(String title, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseEstimate item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodCloseEstimate> apply(List<PeriodCloseEstimate> items) {
        List<PeriodCloseEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
