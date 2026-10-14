package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict covenant plans. Empty fields match all. */
public record StrictCovenantPlanQuery(String locale, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(StrictCovenantPlan item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictCovenantPlan> apply(List<StrictCovenantPlan> items) {
        List<StrictCovenantPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
