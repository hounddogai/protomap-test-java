package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional filing baselines. Empty fields match all. */
public record RegionalFilingBaselineQuery(String category, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(RegionalFilingBaseline item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<RegionalFilingBaseline> apply(List<RegionalFilingBaseline> items) {
        List<RegionalFilingBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
