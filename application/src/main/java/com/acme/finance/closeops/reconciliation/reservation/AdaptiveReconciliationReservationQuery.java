package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive reconciliation reservations. Empty fields match all. */
public record AdaptiveReconciliationReservationQuery(String locale, int minVersion, List<String> statuses, int limit) {
    public boolean matches(AdaptiveReconciliationReservation item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveReconciliationReservation> apply(List<AdaptiveReconciliationReservation> items) {
        List<AdaptiveReconciliationReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
