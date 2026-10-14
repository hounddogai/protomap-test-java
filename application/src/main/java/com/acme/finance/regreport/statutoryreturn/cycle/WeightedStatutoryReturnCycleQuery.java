package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted statutory return cycles. Empty fields match all. */
public record WeightedStatutoryReturnCycleQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(WeightedStatutoryReturnCycle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedStatutoryReturnCycle> apply(List<WeightedStatutoryReturnCycle> items) {
        List<WeightedStatutoryReturnCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
