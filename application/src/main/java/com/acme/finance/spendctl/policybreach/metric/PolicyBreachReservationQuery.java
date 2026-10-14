package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach reservations. Empty fields match all. */
public record PolicyBreachReservationQuery(String label, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachReservation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachReservation> apply(List<PolicyBreachReservation> items) {
        List<PolicyBreachReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
