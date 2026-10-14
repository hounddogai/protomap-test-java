package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects bank statement metrics. Empty fields match all. */
public record BankStatementMetricQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(BankStatementMetric item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BankStatementMetric> apply(List<BankStatementMetric> items) {
        List<BankStatementMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
