package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled reconciliation audits. Empty fields match all. */
public record ScheduledReconciliationAuditQuery(String name, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(ScheduledReconciliationAudit item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledReconciliationAudit> apply(List<ScheduledReconciliationAudit> items) {
        List<ScheduledReconciliationAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
