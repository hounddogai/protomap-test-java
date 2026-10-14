package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered variance policies. Empty fields match all. */
public record TieredVariancePolicyQuery(String channel, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(TieredVariancePolicy item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredVariancePolicy> apply(List<TieredVariancePolicy> items) {
        List<TieredVariancePolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
