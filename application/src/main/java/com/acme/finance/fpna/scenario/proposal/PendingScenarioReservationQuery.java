package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending scenario reservations. Empty fields match all. */
public record PendingScenarioReservationQuery(String label, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(PendingScenarioReservation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingScenarioReservation> apply(List<PendingScenarioReservation> items) {
        List<PendingScenarioReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
