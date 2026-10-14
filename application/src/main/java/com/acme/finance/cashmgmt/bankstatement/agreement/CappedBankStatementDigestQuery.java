package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped bank statement digests. Empty fields match all. */
public record CappedBankStatementDigestQuery(String name, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(CappedBankStatementDigest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<CappedBankStatementDigest> apply(List<CappedBankStatementDigest> items) {
        List<CappedBankStatementDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
