package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched standalone price claims. Empty fields match all. */
public record BatchedStandalonePriceClaimQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(BatchedStandalonePriceClaim item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<BatchedStandalonePriceClaim> apply(List<BatchedStandalonePriceClaim> items) {
        List<BatchedStandalonePriceClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
