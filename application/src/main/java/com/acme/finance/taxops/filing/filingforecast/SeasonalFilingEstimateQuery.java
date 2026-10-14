package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal filing estimates. Empty fields match all. */
public record SeasonalFilingEstimateQuery(String title, double minRate, List<String> statuses, int limit) {
    public boolean matches(SeasonalFilingEstimate item) {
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

    public List<SeasonalFilingEstimate> apply(List<SeasonalFilingEstimate> items) {
        List<SeasonalFilingEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
