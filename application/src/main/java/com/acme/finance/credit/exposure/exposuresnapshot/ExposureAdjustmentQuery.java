package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects exposure adjustments. Empty fields match all. */
public record ExposureAdjustmentQuery(String title, double minRate, List<String> statuses, int limit) {
    public boolean matches(ExposureAdjustment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<ExposureAdjustment> apply(List<ExposureAdjustment> items) {
        List<ExposureAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
