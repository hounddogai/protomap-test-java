package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict accrual summaries. Empty fields match all. */
public record StrictAccrualSummaryQuery(String region, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(StrictAccrualSummary item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictAccrualSummary> apply(List<StrictAccrualSummary> items) {
        List<StrictAccrualSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
