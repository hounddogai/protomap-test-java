package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy allocation records. Empty fields match all. */
public record LegacyAllocationRecordQuery(String channel, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(LegacyAllocationRecord item) {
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

    public List<LegacyAllocationRecord> apply(List<LegacyAllocationRecord> items) {
        List<LegacyAllocationRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
