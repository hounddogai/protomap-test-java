package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy statutory return reservations. Empty fields match all. */
public record LegacyStatutoryReturnReservationQuery(
        String country,
        double minFxRate,
        List<String> statuses,
        int limit) {
    public boolean matches(LegacyStatutoryReturnReservation item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyStatutoryReturnReservation> apply(List<LegacyStatutoryReturnReservation> items) {
        List<LegacyStatutoryReturnReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
