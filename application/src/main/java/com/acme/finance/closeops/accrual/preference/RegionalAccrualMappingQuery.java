package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional accrual mappings. Empty fields match all. */
public record RegionalAccrualMappingQuery(String category, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(RegionalAccrualMapping item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalAccrualMapping> apply(List<RegionalAccrualMapping> items) {
        List<RegionalAccrualMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
