package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax return audits. Empty fields match all. */
public record TaxReturnAuditQuery(String locale, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(TaxReturnAudit item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxReturnAudit> apply(List<TaxReturnAudit> items) {
        List<TaxReturnAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
