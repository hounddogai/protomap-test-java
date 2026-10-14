package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects schedule ledgers. Empty fields match all. */
public record ScheduleLedgerQuery(String country, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(ScheduleLedger item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<ScheduleLedger> apply(List<ScheduleLedger> items) {
        List<ScheduleLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
