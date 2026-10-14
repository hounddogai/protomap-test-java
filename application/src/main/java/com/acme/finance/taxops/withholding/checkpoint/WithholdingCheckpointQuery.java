package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects withholding checkpoints. Empty fields match all. */
public record WithholdingCheckpointQuery(String channel, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(WithholdingCheckpoint item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<WithholdingCheckpoint> apply(List<WithholdingCheckpoint> items) {
        List<WithholdingCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
