package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled covenant entries. Empty fields match all. */
public record ScheduledCovenantEntryQuery(String country, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(ScheduledCovenantEntry item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledCovenantEntry> apply(List<ScheduledCovenantEntry> items) {
        List<ScheduledCovenantEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
