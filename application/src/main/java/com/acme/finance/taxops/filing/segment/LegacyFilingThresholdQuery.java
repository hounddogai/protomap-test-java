package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy filing thresholds. Empty fields match all. */
public record LegacyFilingThresholdQuery(String country, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(LegacyFilingThreshold item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyFilingThreshold> apply(List<LegacyFilingThreshold> items) {
        List<LegacyFilingThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
