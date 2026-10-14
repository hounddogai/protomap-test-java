package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule agreements. Empty fields match all. */
public record PaymentScheduleAgreementQuery(String unit, int minRetries, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleAgreement item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleAgreement> apply(List<PaymentScheduleAgreement> items) {
        List<PaymentScheduleAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
