package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy reconciliation audits. Empty fields match all. */
public record LegacyReconciliationAuditQuery(String channel, int minVersion, List<String> statuses, int limit) {
    public boolean matches(LegacyReconciliationAudit item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<LegacyReconciliationAudit> apply(List<LegacyReconciliationAudit> items) {
        List<LegacyReconciliationAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
