package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted accrual audits. Empty fields match all. */
public record WeightedAccrualAuditQuery(String locale, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(WeightedAccrualAudit item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedAccrualAudit> apply(List<WeightedAccrualAudit> items) {
        List<WeightedAccrualAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
