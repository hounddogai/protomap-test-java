package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global filing adjustments. Empty fields match all. */
public record GlobalFilingAdjustmentQuery(String title, double minExposure, List<String> statuses, int limit) {
    public boolean matches(GlobalFilingAdjustment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalFilingAdjustment> apply(List<GlobalFilingAdjustment> items) {
        List<GlobalFilingAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
