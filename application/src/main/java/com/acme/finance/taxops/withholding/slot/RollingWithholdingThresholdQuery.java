package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling withholding thresholds. Empty fields match all. */
public record RollingWithholdingThresholdQuery(String country, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(RollingWithholdingThreshold item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<RollingWithholdingThreshold> apply(List<RollingWithholdingThreshold> items) {
        List<RollingWithholdingThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
