package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched statutory return claims. Empty fields match all. */
public record BatchedStatutoryReturnClaimQuery(String label, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(BatchedStatutoryReturnClaim item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedStatutoryReturnClaim> apply(List<BatchedStatutoryReturnClaim> items) {
        List<BatchedStatutoryReturnClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
