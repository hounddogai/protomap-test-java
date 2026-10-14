package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional credit line slots. Empty fields match all. */
public record RegionalCreditLineSlotQuery(String label, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(RegionalCreditLineSlot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalCreditLineSlot> apply(List<RegionalCreditLineSlot> items) {
        List<RegionalCreditLineSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
