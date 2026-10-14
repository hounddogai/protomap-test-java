package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered sweep reviews. Empty fields match all. */
public record TieredSweepReviewQuery(String channel, int minVersion, List<String> statuses, int limit) {
    public boolean matches(TieredSweepReview item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredSweepReview> apply(List<TieredSweepReview> items) {
        List<TieredSweepReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
