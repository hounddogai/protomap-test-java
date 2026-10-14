package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled billing thresholds. Empty fields match all. */
public record ScheduledBillingThresholdQuery(String unit, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(ScheduledBillingThreshold item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledBillingThreshold> apply(List<ScheduledBillingThreshold> items) {
        List<ScheduledBillingThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
