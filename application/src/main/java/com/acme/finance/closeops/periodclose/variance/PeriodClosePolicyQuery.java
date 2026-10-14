package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close policies. Empty fields match all. */
public record PeriodClosePolicyQuery(String label, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(PeriodClosePolicy item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodClosePolicy> apply(List<PeriodClosePolicy> items) {
        List<PeriodClosePolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
