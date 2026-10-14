package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default filing thresholds. Empty fields match all. */
public record DefaultFilingThresholdQuery(String region, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(DefaultFilingThreshold item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<DefaultFilingThreshold> apply(List<DefaultFilingThreshold> items) {
        List<DefaultFilingThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
