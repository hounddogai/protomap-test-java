package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted amortization reservations. Empty fields match all. */
public record WeightedAmortizationReservationQuery(String country, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(WeightedAmortizationReservation item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedAmortizationReservation> apply(List<WeightedAmortizationReservation> items) {
        List<WeightedAmortizationReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
