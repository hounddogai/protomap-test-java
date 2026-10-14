package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule forecasts. Empty fields match all. */
public record PaymentScheduleForecastQuery(String name, double minAmount, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleForecast item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleForecast> apply(List<PaymentScheduleForecast> items) {
        List<PaymentScheduleForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
