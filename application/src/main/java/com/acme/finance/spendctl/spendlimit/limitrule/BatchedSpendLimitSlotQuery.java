package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched spend limit slots. Empty fields match all. */
public record BatchedSpendLimitSlotQuery(String name, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(BatchedSpendLimitSlot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedSpendLimitSlot> apply(List<BatchedSpendLimitSlot> items) {
        List<BatchedSpendLimitSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
