package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched filing audits. Empty fields match all. */
public record BatchedFilingAuditQuery(String unit, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(BatchedFilingAudit item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedFilingAudit> apply(List<BatchedFilingAudit> items) {
        List<BatchedFilingAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
