package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered period close audits. Empty fields match all. */
public record TieredPeriodCloseAuditQuery(String region, double minRate, List<String> statuses, int limit) {
    public boolean matches(TieredPeriodCloseAudit item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<TieredPeriodCloseAudit> apply(List<TieredPeriodCloseAudit> items) {
        List<TieredPeriodCloseAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
