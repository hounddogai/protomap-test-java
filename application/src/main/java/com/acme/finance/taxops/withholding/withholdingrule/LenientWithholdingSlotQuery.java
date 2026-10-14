package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient withholding slots. Empty fields match all. */
public record LenientWithholdingSlotQuery(String label, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(LenientWithholdingSlot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientWithholdingSlot> apply(List<LenientWithholdingSlot> items) {
        List<LenientWithholdingSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
