package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled consolidation reservations. Empty fields match all. */
public record ScheduledConsolidationReservationQuery(String label, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(ScheduledConsolidationReservation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<ScheduledConsolidationReservation> apply(List<ScheduledConsolidationReservation> items) {
        List<ScheduledConsolidationReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
