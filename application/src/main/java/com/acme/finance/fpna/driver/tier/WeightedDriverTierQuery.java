package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted driver tiers. Empty fields match all. */
public record WeightedDriverTierQuery(String title, double minAmount, List<String> statuses, int limit) {
    public boolean matches(WeightedDriverTier item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<WeightedDriverTier> apply(List<WeightedDriverTier> items) {
        List<WeightedDriverTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
