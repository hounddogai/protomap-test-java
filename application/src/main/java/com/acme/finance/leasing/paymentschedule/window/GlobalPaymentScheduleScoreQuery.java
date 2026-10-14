package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global payment schedule scores. Empty fields match all. */
public record GlobalPaymentScheduleScoreQuery(String locale, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(GlobalPaymentScheduleScore item) {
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

    public List<GlobalPaymentScheduleScore> apply(List<GlobalPaymentScheduleScore> items) {
        List<GlobalPaymentScheduleScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
