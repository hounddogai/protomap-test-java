package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy renewal cycles. Empty fields match all. */
public record LegacyRenewalCycleQuery(String label, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(LegacyRenewalCycle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<LegacyRenewalCycle> apply(List<LegacyRenewalCycle> items) {
        List<LegacyRenewalCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
