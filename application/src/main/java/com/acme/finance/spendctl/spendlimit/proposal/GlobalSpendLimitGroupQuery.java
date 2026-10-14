package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global spend limit groups. Empty fields match all. */
public record GlobalSpendLimitGroupQuery(String label, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(GlobalSpendLimitGroup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalSpendLimitGroup> apply(List<GlobalSpendLimitGroup> items) {
        List<GlobalSpendLimitGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
