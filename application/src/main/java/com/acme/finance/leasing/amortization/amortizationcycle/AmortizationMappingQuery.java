package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects amortization mappings. Empty fields match all. */
public record AmortizationMappingQuery(String title, int minPriority, List<String> statuses, int limit) {
    public boolean matches(AmortizationMapping item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AmortizationMapping> apply(List<AmortizationMapping> items) {
        List<AmortizationMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
