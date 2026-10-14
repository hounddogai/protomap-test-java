package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects withholding slots. Empty fields match all. */
public record WithholdingSlotQuery(String unit, double minBudget, List<String> statuses, int limit) {
    public boolean matches(WithholdingSlot item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WithholdingSlot> apply(List<WithholdingSlot> items) {
        List<WithholdingSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
