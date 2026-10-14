package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal capital call reservations. Empty fields match all. */
public record SeasonalCapitalCallReservationQuery(String name, double minWeight, List<String> statuses, int limit) {
    public boolean matches(SeasonalCapitalCallReservation item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalCapitalCallReservation> apply(List<SeasonalCapitalCallReservation> items) {
        List<SeasonalCapitalCallReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
