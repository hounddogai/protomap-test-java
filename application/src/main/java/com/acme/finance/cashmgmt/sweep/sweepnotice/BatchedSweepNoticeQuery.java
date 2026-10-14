package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched sweep notices. Empty fields match all. */
public record BatchedSweepNoticeQuery(String name, int minSequence, List<String> statuses, int limit) {
    public boolean matches(BatchedSweepNotice item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<BatchedSweepNotice> apply(List<BatchedSweepNotice> items) {
        List<BatchedSweepNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
