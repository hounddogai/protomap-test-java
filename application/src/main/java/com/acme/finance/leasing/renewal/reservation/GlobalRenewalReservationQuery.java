package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global renewal reservations. Empty fields match all. */
public record GlobalRenewalReservationQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(GlobalRenewalReservation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<GlobalRenewalReservation> apply(List<GlobalRenewalReservation> items) {
        List<GlobalRenewalReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
