package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient right of use slots. Empty fields match all. */
public record LenientRightOfUseSlotQuery(String channel, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(LenientRightOfUseSlot item) {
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

    public List<LenientRightOfUseSlot> apply(List<LenientRightOfUseSlot> items) {
        List<LenientRightOfUseSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
