package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return variances. Empty fields match all. */
public record StatutoryReturnVarianceQuery(String label, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnVariance item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnVariance> apply(List<StatutoryReturnVariance> items) {
        List<StatutoryReturnVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
