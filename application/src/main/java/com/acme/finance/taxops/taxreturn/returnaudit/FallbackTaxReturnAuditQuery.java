package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback tax return audits. Empty fields match all. */
public record FallbackTaxReturnAuditQuery(String source, double minAmount, List<String> statuses, int limit) {
    public boolean matches(FallbackTaxReturnAudit item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<FallbackTaxReturnAudit> apply(List<FallbackTaxReturnAudit> items) {
        List<FallbackTaxReturnAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
