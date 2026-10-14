package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual bank statement groups. Empty fields match all. */
public record ManualBankStatementGroupQuery(String name, double minRatio, List<String> statuses, int limit) {
    public boolean matches(ManualBankStatementGroup item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualBankStatementGroup> apply(List<ManualBankStatementGroup> items) {
        List<ManualBankStatementGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
