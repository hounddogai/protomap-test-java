package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict withholding slots. Empty fields match all. */
public record StrictWithholdingSlotQuery(String label, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(StrictWithholdingSlot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<StrictWithholdingSlot> apply(List<StrictWithholdingSlot> items) {
        List<StrictWithholdingSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
