package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling driver summaries. Empty fields match all. */
public record RollingDriverSummaryQuery(String label, double minCost, List<String> statuses, int limit) {
    public boolean matches(RollingDriverSummary item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingDriverSummary> apply(List<RollingDriverSummary> items) {
        List<RollingDriverSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
