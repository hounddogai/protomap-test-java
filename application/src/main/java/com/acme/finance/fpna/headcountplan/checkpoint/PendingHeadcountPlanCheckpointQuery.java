package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending headcount plan checkpoints. Empty fields match all. */
public record PendingHeadcountPlanCheckpointQuery(String locale, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(PendingHeadcountPlanCheckpoint item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingHeadcountPlanCheckpoint> apply(List<PendingHeadcountPlanCheckpoint> items) {
        List<PendingHeadcountPlanCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
