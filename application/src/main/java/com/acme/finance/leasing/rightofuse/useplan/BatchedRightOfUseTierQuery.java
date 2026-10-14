package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched right of use tiers. Empty fields match all. */
public record BatchedRightOfUseTierQuery(String source, double minBudget, List<String> statuses, int limit) {
    public boolean matches(BatchedRightOfUseTier item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<BatchedRightOfUseTier> apply(List<BatchedRightOfUseTier> items) {
        List<BatchedRightOfUseTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
