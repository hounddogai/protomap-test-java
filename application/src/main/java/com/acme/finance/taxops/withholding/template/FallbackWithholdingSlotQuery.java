package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback withholding slots. Empty fields match all. */
public record FallbackWithholdingSlotQuery(String channel, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(FallbackWithholdingSlot item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackWithholdingSlot> apply(List<FallbackWithholdingSlot> items) {
        List<FallbackWithholdingSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
