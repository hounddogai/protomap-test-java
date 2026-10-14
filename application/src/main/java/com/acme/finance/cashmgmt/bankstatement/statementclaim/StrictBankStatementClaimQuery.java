package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict bank statement claims. Empty fields match all. */
public record StrictBankStatementClaimQuery(String name, int minRetries, List<String> statuses, int limit) {
    public boolean matches(StrictBankStatementClaim item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictBankStatementClaim> apply(List<StrictBankStatementClaim> items) {
        List<StrictBankStatementClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
