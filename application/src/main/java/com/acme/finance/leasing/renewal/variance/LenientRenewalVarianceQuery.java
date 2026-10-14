package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient renewal variances. Empty fields match all. */
public record LenientRenewalVarianceQuery(String region, double minWeight, List<String> statuses, int limit) {
    public boolean matches(LenientRenewalVariance item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientRenewalVariance> apply(List<LenientRenewalVariance> items) {
        List<LenientRenewalVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
