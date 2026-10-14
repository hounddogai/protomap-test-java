package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending bank statement estimates. Empty fields match all. */
public record PendingBankStatementEstimateQuery(String channel, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(PendingBankStatementEstimate item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<PendingBankStatementEstimate> apply(List<PendingBankStatementEstimate> items) {
        List<PendingBankStatementEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
