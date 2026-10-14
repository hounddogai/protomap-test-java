package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched schedule ledgers. Empty fields match all. */
public record BatchedScheduleLedgerQuery(String country, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(BatchedScheduleLedger item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<BatchedScheduleLedger> apply(List<BatchedScheduleLedger> items) {
        List<BatchedScheduleLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
