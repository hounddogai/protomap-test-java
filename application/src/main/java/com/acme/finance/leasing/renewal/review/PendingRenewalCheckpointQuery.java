package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending renewal checkpoints. Empty fields match all. */
public record PendingRenewalCheckpointQuery(String locale, int minSequence, List<String> statuses, int limit) {
    public boolean matches(PendingRenewalCheckpoint item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingRenewalCheckpoint> apply(List<PendingRenewalCheckpoint> items) {
        List<PendingRenewalCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
