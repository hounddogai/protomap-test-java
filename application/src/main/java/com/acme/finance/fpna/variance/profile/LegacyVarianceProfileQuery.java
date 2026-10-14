package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy variance profiles. Empty fields match all. */
public record LegacyVarianceProfileQuery(String channel, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(LegacyVarianceProfile item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyVarianceProfile> apply(List<LegacyVarianceProfile> items) {
        List<LegacyVarianceProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
