package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict tax return audits. Empty fields match all. */
public record StrictTaxReturnAuditQuery(String title, double minAmount, List<String> statuses, int limit) {
    public boolean matches(StrictTaxReturnAudit item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictTaxReturnAudit> apply(List<StrictTaxReturnAudit> items) {
        List<StrictTaxReturnAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
