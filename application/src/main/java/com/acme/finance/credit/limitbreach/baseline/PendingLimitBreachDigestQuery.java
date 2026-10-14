package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending limit breach digests. Empty fields match all. */
public record PendingLimitBreachDigestQuery(String category, double minCost, List<String> statuses, int limit) {
    public boolean matches(PendingLimitBreachDigest item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingLimitBreachDigest> apply(List<PendingLimitBreachDigest> items) {
        List<PendingLimitBreachDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
