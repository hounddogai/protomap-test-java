package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation reservations. Empty fields match all. */
public record PerformanceObligationReservationQuery(String country, double minRate, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationReservation item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationReservation> apply(List<PerformanceObligationReservation> items) {
        List<PerformanceObligationReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
