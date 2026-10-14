package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched credit line rollups. Empty fields match all. */
public record BatchedCreditLineRollupQuery(String title, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(BatchedCreditLineRollup item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedCreditLineRollup> apply(List<BatchedCreditLineRollup> items) {
        List<BatchedCreditLineRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
