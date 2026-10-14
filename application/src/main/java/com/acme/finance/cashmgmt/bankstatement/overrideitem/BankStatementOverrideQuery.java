package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects bank statement overrides. Empty fields match all. */
public record BankStatementOverrideQuery(String name, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(BankStatementOverride item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BankStatementOverride> apply(List<BankStatementOverride> items) {
        List<BankStatementOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
