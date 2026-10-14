package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects variance claims. Empty fields match all. */
public record VarianceClaimQuery(String country, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(VarianceClaim item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<VarianceClaim> apply(List<VarianceClaim> items) {
        List<VarianceClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
