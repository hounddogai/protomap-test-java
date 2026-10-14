package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled covenant audits. Empty fields match all. */
public record ScheduledCovenantAuditQuery(String unit, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(ScheduledCovenantAudit item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledCovenantAudit> apply(List<ScheduledCovenantAudit> items) {
        List<ScheduledCovenantAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
