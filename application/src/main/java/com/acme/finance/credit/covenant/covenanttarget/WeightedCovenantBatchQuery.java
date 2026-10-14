package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted covenant batches. Empty fields match all. */
public record WeightedCovenantBatchQuery(String country, double minWeight, List<String> statuses, int limit) {
    public boolean matches(WeightedCovenantBatch item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedCovenantBatch> apply(List<WeightedCovenantBatch> items) {
        List<WeightedCovenantBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
