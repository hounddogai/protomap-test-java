package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default variance targets. Empty fields match all. */
public record DefaultVarianceTargetQuery(String region, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(DefaultVarianceTarget item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultVarianceTarget> apply(List<DefaultVarianceTarget> items) {
        List<DefaultVarianceTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
