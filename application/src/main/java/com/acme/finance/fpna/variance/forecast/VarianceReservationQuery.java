package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects variance reservations. Empty fields match all. */
public record VarianceReservationQuery(String country, int minRevision, List<String> statuses, int limit) {
    public boolean matches(VarianceReservation item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<VarianceReservation> apply(List<VarianceReservation> items) {
        List<VarianceReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
