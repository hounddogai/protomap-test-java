package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain snapshots. Empty fields match all. */
public record ApprovalChainSnapshotQuery(String label, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainSnapshot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainSnapshot> apply(List<ApprovalChainSnapshot> items) {
        List<ApprovalChainSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
