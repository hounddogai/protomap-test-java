package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global exposure mappings. Empty fields match all. */
public record GlobalExposureMappingQuery(String name, double minRate, List<String> statuses, int limit) {
    public boolean matches(GlobalExposureMapping item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalExposureMapping> apply(List<GlobalExposureMapping> items) {
        List<GlobalExposureMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
