package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling statutory return summaries. Empty fields match all. */
public record RollingStatutoryReturnSummaryQuery(String name, double minExposure, List<String> statuses, int limit) {
    public boolean matches(RollingStatutoryReturnSummary item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<RollingStatutoryReturnSummary> apply(List<RollingStatutoryReturnSummary> items) {
        List<RollingStatutoryReturnSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
