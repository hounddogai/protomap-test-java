package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects bank statement requests. Empty fields match all. */
public record BankStatementRequestQuery(String label, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(BankStatementRequest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BankStatementRequest> apply(List<BankStatementRequest> items) {
        List<BankStatementRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
