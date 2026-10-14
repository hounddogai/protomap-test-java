package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary covenant audits. Empty fields match all. */
public record PrimaryCovenantAuditQuery(String label, int minVersion, List<String> statuses, int limit) {
    public boolean matches(PrimaryCovenantAudit item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<PrimaryCovenantAudit> apply(List<PrimaryCovenantAudit> items) {
        List<PrimaryCovenantAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
