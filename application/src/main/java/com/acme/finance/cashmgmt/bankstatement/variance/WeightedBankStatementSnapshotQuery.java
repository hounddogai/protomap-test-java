package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted bank statement snapshots. Empty fields match all. */
public record WeightedBankStatementSnapshotQuery(String label, int minRevision, List<String> statuses, int limit) {
    public boolean matches(WeightedBankStatementSnapshot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedBankStatementSnapshot> apply(List<WeightedBankStatementSnapshot> items) {
        List<WeightedBankStatementSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
