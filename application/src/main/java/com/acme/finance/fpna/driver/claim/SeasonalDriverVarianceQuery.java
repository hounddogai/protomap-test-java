package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal driver variances. Empty fields match all. */
public record SeasonalDriverVarianceQuery(String region, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(SeasonalDriverVariance item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<SeasonalDriverVariance> apply(List<SeasonalDriverVariance> items) {
        List<SeasonalDriverVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
