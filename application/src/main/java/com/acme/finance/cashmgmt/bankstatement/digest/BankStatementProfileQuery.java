package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects bank statement profiles. Empty fields match all. */
public record BankStatementProfileQuery(String title, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(BankStatementProfile item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BankStatementProfile> apply(List<BankStatementProfile> items) {
        List<BankStatementProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
