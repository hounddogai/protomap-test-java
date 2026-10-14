package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive variance profiles. Empty fields match all. */
public record AdaptiveVarianceProfileQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(AdaptiveVarianceProfile item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<AdaptiveVarianceProfile> apply(List<AdaptiveVarianceProfile> items) {
        List<AdaptiveVarianceProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
