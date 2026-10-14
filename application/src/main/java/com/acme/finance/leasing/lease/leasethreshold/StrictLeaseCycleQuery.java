package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict lease cycles. Empty fields match all. */
public record StrictLeaseCycleQuery(String label, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(StrictLeaseCycle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictLeaseCycle> apply(List<StrictLeaseCycle> items) {
        List<StrictLeaseCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
