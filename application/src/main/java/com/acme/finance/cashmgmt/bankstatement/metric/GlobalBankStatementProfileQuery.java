package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global bank statement profiles. Empty fields match all. */
public record GlobalBankStatementProfileQuery(String title, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(GlobalBankStatementProfile item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalBankStatementProfile> apply(List<GlobalBankStatementProfile> items) {
        List<GlobalBankStatementProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
