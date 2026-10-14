package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending deferral checkpoints. Empty fields match all. */
public record PendingDeferralCheckpointQuery(String name, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(PendingDeferralCheckpoint item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingDeferralCheckpoint> apply(List<PendingDeferralCheckpoint> items) {
        List<PendingDeferralCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
