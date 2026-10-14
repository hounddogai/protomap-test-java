package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched spend limit targets. Empty fields match all. */
public record BatchedSpendLimitTargetQuery(String unit, double minRatio, List<String> statuses, int limit) {
    public boolean matches(BatchedSpendLimitTarget item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedSpendLimitTarget> apply(List<BatchedSpendLimitTarget> items) {
        List<BatchedSpendLimitTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
