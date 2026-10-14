package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy payment schedule reservations. Empty fields match all. */
public record LegacyPaymentScheduleReservationQuery(String locale, int minRevision, List<String> statuses, int limit) {
    public boolean matches(LegacyPaymentScheduleReservation item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<LegacyPaymentScheduleReservation> apply(List<LegacyPaymentScheduleReservation> items) {
        List<LegacyPaymentScheduleReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
