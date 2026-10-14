package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched billing checkpoints. Empty fields match all. */
public record BatchedBillingCheckpointQuery(String locale, double minScore, List<String> statuses, int limit) {
    public boolean matches(BatchedBillingCheckpoint item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedBillingCheckpoint> apply(List<BatchedBillingCheckpoint> items) {
        List<BatchedBillingCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
