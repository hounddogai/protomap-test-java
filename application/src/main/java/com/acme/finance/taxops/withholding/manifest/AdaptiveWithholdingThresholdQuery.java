package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive withholding thresholds. Empty fields match all. */
public record AdaptiveWithholdingThresholdQuery(String title, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(AdaptiveWithholdingThreshold item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<AdaptiveWithholdingThreshold> apply(List<AdaptiveWithholdingThreshold> items) {
        List<AdaptiveWithholdingThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
