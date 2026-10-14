package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled rating summaries. Empty fields match all. */
public record ScheduledRatingSummaryQuery(String category, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(ScheduledRatingSummary item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<ScheduledRatingSummary> apply(List<ScheduledRatingSummary> items) {
        List<ScheduledRatingSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
