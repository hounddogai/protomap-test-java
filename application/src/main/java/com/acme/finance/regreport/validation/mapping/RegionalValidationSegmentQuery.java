package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional validation segments. Empty fields match all. */
public record RegionalValidationSegmentQuery(String unit, double minCost, List<String> statuses, int limit) {
    public boolean matches(RegionalValidationSegment item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalValidationSegment> apply(List<RegionalValidationSegment> items) {
        List<RegionalValidationSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
