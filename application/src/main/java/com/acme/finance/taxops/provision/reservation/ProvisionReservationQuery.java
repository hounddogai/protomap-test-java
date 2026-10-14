package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects provision reservations. Empty fields match all. */
public record ProvisionReservationQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(ProvisionReservation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<ProvisionReservation> apply(List<ProvisionReservation> items) {
        List<ProvisionReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
