package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending filing reservations. Empty fields match all. */
public record PendingFilingReservationQuery(String locale, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(PendingFilingReservation item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingFilingReservation> apply(List<PendingFilingReservation> items) {
        List<PendingFilingReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
