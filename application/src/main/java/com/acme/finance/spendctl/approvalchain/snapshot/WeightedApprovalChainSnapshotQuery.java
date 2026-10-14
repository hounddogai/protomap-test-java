package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted approval chain snapshots. Empty fields match all. */
public record WeightedApprovalChainSnapshotQuery(String unit, int minVersion, List<String> statuses, int limit) {
    public boolean matches(WeightedApprovalChainSnapshot item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedApprovalChainSnapshot> apply(List<WeightedApprovalChainSnapshot> items) {
        List<WeightedApprovalChainSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
