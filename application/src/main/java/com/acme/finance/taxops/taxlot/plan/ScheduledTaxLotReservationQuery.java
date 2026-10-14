package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled tax lot reservations. Empty fields match all. */
public record ScheduledTaxLotReservationQuery(String country, double minMargin, List<String> statuses, int limit) {
    public boolean matches(ScheduledTaxLotReservation item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledTaxLotReservation> apply(List<ScheduledTaxLotReservation> items) {
        List<ScheduledTaxLotReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
