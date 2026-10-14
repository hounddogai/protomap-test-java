package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient limit breach estimates. Empty fields match all. */
public record LenientLimitBreachEstimateQuery(String label, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(LenientLimitBreachEstimate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientLimitBreachEstimate> apply(List<LenientLimitBreachEstimate> items) {
        List<LenientLimitBreachEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
