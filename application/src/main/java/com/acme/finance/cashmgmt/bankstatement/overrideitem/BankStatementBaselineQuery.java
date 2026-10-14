package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects bank statement baselines. Empty fields match all. */
public record BankStatementBaselineQuery(String label, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(BankStatementBaseline item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BankStatementBaseline> apply(List<BankStatementBaseline> items) {
        List<BankStatementBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
