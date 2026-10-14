package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global capital call reservations. Empty fields match all. */
public record GlobalCapitalCallReservationQuery(String locale, double minCost, List<String> statuses, int limit) {
    public boolean matches(GlobalCapitalCallReservation item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalCapitalCallReservation> apply(List<GlobalCapitalCallReservation> items) {
        List<GlobalCapitalCallReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
