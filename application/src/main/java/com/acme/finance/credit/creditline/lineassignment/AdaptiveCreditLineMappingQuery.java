package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive credit line mappings. Empty fields match all. */
public record AdaptiveCreditLineMappingQuery(String unit, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(AdaptiveCreditLineMapping item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveCreditLineMapping> apply(List<AdaptiveCreditLineMapping> items) {
        List<AdaptiveCreditLineMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
