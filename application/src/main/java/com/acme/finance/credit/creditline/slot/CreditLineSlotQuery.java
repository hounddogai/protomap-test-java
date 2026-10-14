package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects credit line slots. Empty fields match all. */
public record CreditLineSlotQuery(String channel, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(CreditLineSlot item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CreditLineSlot> apply(List<CreditLineSlot> items) {
        List<CreditLineSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
