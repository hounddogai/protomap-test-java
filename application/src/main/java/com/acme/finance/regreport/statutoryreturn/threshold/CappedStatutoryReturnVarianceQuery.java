package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped statutory return variances. Empty fields match all. */
public record CappedStatutoryReturnVarianceQuery(String label, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(CappedStatutoryReturnVariance item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedStatutoryReturnVariance> apply(List<CappedStatutoryReturnVariance> items) {
        List<CappedStatutoryReturnVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
