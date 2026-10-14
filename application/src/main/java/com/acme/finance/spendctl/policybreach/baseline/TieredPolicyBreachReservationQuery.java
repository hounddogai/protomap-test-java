package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered policy breach reservations. Empty fields match all. */
public record TieredPolicyBreachReservationQuery(String label, int minPriority, List<String> statuses, int limit) {
    public boolean matches(TieredPolicyBreachReservation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredPolicyBreachReservation> apply(List<TieredPolicyBreachReservation> items) {
        List<TieredPolicyBreachReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
