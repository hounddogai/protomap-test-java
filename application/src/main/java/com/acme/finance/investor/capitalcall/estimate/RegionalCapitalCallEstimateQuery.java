package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional capital call estimates. Empty fields match all. */
public record RegionalCapitalCallEstimateQuery(String locale, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(RegionalCapitalCallEstimate item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalCapitalCallEstimate> apply(List<RegionalCapitalCallEstimate> items) {
        List<RegionalCapitalCallEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
