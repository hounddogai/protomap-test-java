package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled consolidation quotas. Empty fields match all. */
public record ScheduledConsolidationQuotaQuery(String country, double minMargin, List<String> statuses, int limit) {
    public boolean matches(ScheduledConsolidationQuota item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledConsolidationQuota> apply(List<ScheduledConsolidationQuota> items) {
        List<ScheduledConsolidationQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
