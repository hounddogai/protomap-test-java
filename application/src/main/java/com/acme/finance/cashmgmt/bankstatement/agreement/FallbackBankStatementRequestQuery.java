package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback bank statement requests. Empty fields match all. */
public record FallbackBankStatementRequestQuery(String name, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(FallbackBankStatementRequest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackBankStatementRequest> apply(List<FallbackBankStatementRequest> items) {
        List<FallbackBankStatementRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
