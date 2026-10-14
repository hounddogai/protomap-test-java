package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped tax return checkpoints. Empty fields match all. */
public record CappedTaxReturnCheckpointQuery(String name, int minRetries, List<String> statuses, int limit) {
    public boolean matches(CappedTaxReturnCheckpoint item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedTaxReturnCheckpoint> apply(List<CappedTaxReturnCheckpoint> items) {
        List<CappedTaxReturnCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
