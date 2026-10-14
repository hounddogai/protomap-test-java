package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax return checkpoints. Empty fields match all. */
public record TaxReturnCheckpointQuery(String segment, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(TaxReturnCheckpoint item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxReturnCheckpoint> apply(List<TaxReturnCheckpoint> items) {
        List<TaxReturnCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
