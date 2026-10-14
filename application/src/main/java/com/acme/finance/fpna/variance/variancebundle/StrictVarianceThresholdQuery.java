package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict variance thresholds. Empty fields match all. */
public record StrictVarianceThresholdQuery(String channel, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(StrictVarianceThreshold item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictVarianceThreshold> apply(List<StrictVarianceThreshold> items) {
        List<StrictVarianceThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
