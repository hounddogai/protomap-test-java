package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary statutory return variances. Empty fields match all. */
public record PrimaryStatutoryReturnVarianceQuery(String label, int minSequence, List<String> statuses, int limit) {
    public boolean matches(PrimaryStatutoryReturnVariance item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryStatutoryReturnVariance> apply(List<PrimaryStatutoryReturnVariance> items) {
        List<PrimaryStatutoryReturnVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
