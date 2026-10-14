package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled statutory return records. Empty fields match all. */
public record ScheduledStatutoryReturnRecordQuery(String title, double minBudget, List<String> statuses, int limit) {
    public boolean matches(ScheduledStatutoryReturnRecord item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledStatutoryReturnRecord> apply(List<ScheduledStatutoryReturnRecord> items) {
        List<ScheduledStatutoryReturnRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
