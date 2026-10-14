package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global withholding checkpoints. Empty fields match all. */
public record GlobalWithholdingCheckpointQuery(String segment, double minMargin, List<String> statuses, int limit) {
    public boolean matches(GlobalWithholdingCheckpoint item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalWithholdingCheckpoint> apply(List<GlobalWithholdingCheckpoint> items) {
        List<GlobalWithholdingCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
