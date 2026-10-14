package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered payment schedule rollups. Empty fields match all. */
public record TieredPaymentScheduleRollupQuery(String title, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(TieredPaymentScheduleRollup item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<TieredPaymentScheduleRollup> apply(List<TieredPaymentScheduleRollup> items) {
        List<TieredPaymentScheduleRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
