package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped right of use plans. Empty fields match all. */
public record CappedRightOfUsePlanQuery(String label, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(CappedRightOfUsePlan item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedRightOfUsePlan> apply(List<CappedRightOfUsePlan> items) {
        List<CappedRightOfUsePlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
