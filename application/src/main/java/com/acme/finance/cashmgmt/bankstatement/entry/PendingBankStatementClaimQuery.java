package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending bank statement claims. Empty fields match all. */
public record PendingBankStatementClaimQuery(String channel, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(PendingBankStatementClaim item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingBankStatementClaim> apply(List<PendingBankStatementClaim> items) {
        List<PendingBankStatementClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
