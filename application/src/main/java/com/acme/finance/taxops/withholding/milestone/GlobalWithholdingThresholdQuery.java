package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global withholding thresholds. Empty fields match all. */
public record GlobalWithholdingThresholdQuery(String source, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(GlobalWithholdingThreshold item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalWithholdingThreshold> apply(List<GlobalWithholdingThreshold> items) {
        List<GlobalWithholdingThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
