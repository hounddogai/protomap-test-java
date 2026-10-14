package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending variance policies. Empty fields match all. */
public record PendingVariancePolicyQuery(String category, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(PendingVariancePolicy item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingVariancePolicy> apply(List<PendingVariancePolicy> items) {
        List<PendingVariancePolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
