package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling credit line bundles. Empty fields match all. */
public record RollingCreditLineBundleQuery(String category, double minBudget, List<String> statuses, int limit) {
    public boolean matches(RollingCreditLineBundle item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingCreditLineBundle> apply(List<RollingCreditLineBundle> items) {
        List<RollingCreditLineBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
