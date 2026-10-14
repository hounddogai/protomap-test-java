package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects bank statement variances. Empty fields match all. */
public record BankStatementVarianceQuery(String segment, int minPriority, List<String> statuses, int limit) {
    public boolean matches(BankStatementVariance item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BankStatementVariance> apply(List<BankStatementVariance> items) {
        List<BankStatementVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
