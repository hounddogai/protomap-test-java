package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global deferral batches. Empty fields match all. */
public record GlobalDeferralBatchQuery(String segment, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(GlobalDeferralBatch item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalDeferralBatch> apply(List<GlobalDeferralBatch> items) {
        List<GlobalDeferralBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
