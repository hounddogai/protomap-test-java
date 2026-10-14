package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped driver variances. Empty fields match all. */
public record CappedDriverVarianceQuery(String locale, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(CappedDriverVariance item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedDriverVariance> apply(List<CappedDriverVariance> items) {
        List<CappedDriverVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
