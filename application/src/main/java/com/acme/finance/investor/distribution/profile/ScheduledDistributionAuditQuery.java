package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled distribution audits. Empty fields match all. */
public record ScheduledDistributionAuditQuery(String category, int minVersion, List<String> statuses, int limit) {
    public boolean matches(ScheduledDistributionAudit item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledDistributionAudit> apply(List<ScheduledDistributionAudit> items) {
        List<ScheduledDistributionAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
