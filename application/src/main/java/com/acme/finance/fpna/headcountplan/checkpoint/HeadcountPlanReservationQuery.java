package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan reservations. Empty fields match all. */
public record HeadcountPlanReservationQuery(String country, int minLimit, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanReservation item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanReservation> apply(List<HeadcountPlanReservation> items) {
        List<HeadcountPlanReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
