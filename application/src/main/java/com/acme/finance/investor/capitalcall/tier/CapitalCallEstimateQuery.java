package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capital call estimates. Empty fields match all. */
public record CapitalCallEstimateQuery(String category, double minExposure, List<String> statuses, int limit) {
    public boolean matches(CapitalCallEstimate item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<CapitalCallEstimate> apply(List<CapitalCallEstimate> items) {
        List<CapitalCallEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
