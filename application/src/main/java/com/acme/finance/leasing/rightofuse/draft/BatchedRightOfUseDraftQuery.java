package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched right of use drafts. Empty fields match all. */
public record BatchedRightOfUseDraftQuery(String unit, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(BatchedRightOfUseDraft item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedRightOfUseDraft> apply(List<BatchedRightOfUseDraft> items) {
        List<BatchedRightOfUseDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
