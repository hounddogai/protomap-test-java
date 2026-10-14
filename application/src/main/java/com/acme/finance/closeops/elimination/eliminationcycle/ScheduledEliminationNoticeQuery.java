package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled elimination notices. Empty fields match all. */
public record ScheduledEliminationNoticeQuery(String country, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(ScheduledEliminationNotice item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledEliminationNotice> apply(List<ScheduledEliminationNotice> items) {
        List<ScheduledEliminationNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
