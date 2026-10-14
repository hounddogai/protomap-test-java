package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered amortization audits. Empty fields match all. */
public record TieredAmortizationAuditQuery(String title, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(TieredAmortizationAudit item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredAmortizationAudit> apply(List<TieredAmortizationAudit> items) {
        List<TieredAmortizationAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
