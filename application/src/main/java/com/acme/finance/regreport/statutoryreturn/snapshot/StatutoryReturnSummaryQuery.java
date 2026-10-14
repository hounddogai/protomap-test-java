package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return summaries. Empty fields match all. */
public record StatutoryReturnSummaryQuery(String label, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnSummary item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnSummary> apply(List<StatutoryReturnSummary> items) {
        List<StatutoryReturnSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
