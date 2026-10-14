package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling validation segments. Empty fields match all. */
public record RollingValidationSegmentQuery(String label, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(RollingValidationSegment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingValidationSegment> apply(List<RollingValidationSegment> items) {
        List<RollingValidationSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
