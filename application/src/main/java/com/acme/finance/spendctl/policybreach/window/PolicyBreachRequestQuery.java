package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach requests. Empty fields match all. */
public record PolicyBreachRequestQuery(String region, double minAmount, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachRequest item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachRequest> apply(List<PolicyBreachRequest> items) {
        List<PolicyBreachRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
