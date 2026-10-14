package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional tax lot allocations. Empty fields match all. */
public record RegionalTaxLotAllocationQuery(String name, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(RegionalTaxLotAllocation item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<RegionalTaxLotAllocation> apply(List<RegionalTaxLotAllocation> items) {
        List<RegionalTaxLotAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
